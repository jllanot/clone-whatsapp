# WhatsApp‑clone (Db2) — Esquema base + Edge function (ajustado a Estándares CF)

> **Este documento actualiza el diseño a los estándares de Corporación Favorita**: campos auditores en todas las tablas, claves primarias `CHAR(36)` (UUID), evitar sufijo `id` y usar `code`, nombres en inglés con `snake_case`, no eliminación física (usar `STATUS`), y particionamiento por fechas para tablas voluminosas. Además, se ajustan consultas y ejemplos de función para reflejar `*_code` y filtros por `STATUS`/`COMPANY_CODE`.

---

## 1) DDL: esquema lógico (IBM Db2) con estándares

```sql
-- Esquema lógico
CREATE SCHEMA wa; -- WhatsApp-like

-- Helper: NOTA SOBRE PK UUID
-- Estándar: claves primarias CHAR(36) (UUID v4). La asignación debe realizarla la capa de aplicación
-- o, alternativamente, un trigger BEFORE INSERT (requiere revisión del Core de Negocio).

-- Campos auditores requeridos (en TODAS las tablas):
--   COMPANY_CODE INTEGER DEFAULT 1 NOT NULL
--   STATUS       VARCHAR(1) DEFAULT '1' NOT NULL  -- '1' activo, '0' inactivo
--   CREATED_BY_USER        VARCHAR(50) NOT NULL
--   CREATED_DATE           TIMESTAMP NOT NULL DEFAULT CURRENT TIMESTAMP
--   LAST_MODIFIED_BY_USER  VARCHAR(50)
--   LAST_MODIFIED_DATE     TIMESTAMP
--   VERSION      INTEGER DEFAULT 1 NOT NULL
--   CREATED_FROM_IP        VARCHAR(50) NOT NULL
--   UPDATED_FROM_IP        VARCHAR(50)

-- 1.1) Users
CREATE TABLE wa.users (
  user_code      CHAR(36) NOT NULL PRIMARY KEY,               -- UUID v4 como texto
  phone_e164     VARCHAR(20) NOT NULL UNIQUE,                 -- candidata única
  display_name   VARCHAR(100) NOT NULL,
  status_message VARCHAR(140),
  avatar_url     VARCHAR(512),                                -- URL a repositorio externo
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',   -- no se borran; se inactivan
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50)
);

COMMENT ON TABLE wa.users IS 'Application users (profile & settings).';
COMMENT ON COLUMN wa.users.user_code IS 'Primary key (UUID v4, char(36)).';
COMMENT ON COLUMN wa.users.phone_e164 IS 'Unique phone in E.164 format.';
COMMENT ON COLUMN wa.users.status IS '1 active, 0 inactive (soft delete).';

-- 1.2) Devices (multiple sessions per user)
CREATE TABLE wa.devices (
  device_code    CHAR(36) NOT NULL PRIMARY KEY,
  user_code      CHAR(36) NOT NULL,
  platform       VARCHAR(20) NOT NULL,        -- ios | android | web | etc.
  device_label   VARCHAR(100),
  push_token     VARCHAR(255),
  last_seen_at   TIMESTAMP,
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50),
  CONSTRAINT fk_devices_user FOREIGN KEY (user_code) REFERENCES wa.users(user_code)
);
CREATE UNIQUE INDEX ix_devices_push ON wa.devices (push_token);
CREATE INDEX ix_devices_user ON wa.devices (user_code);

-- 1.3) Contacts (per-user address book)
CREATE TABLE wa.contacts (
  owner_user_code   CHAR(36) NOT NULL,        -- dueño de la agenda
  contact_user_code CHAR(36) NOT NULL,        -- contacto existente en users
  alias             VARCHAR(100),
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50),
  CONSTRAINT pk_contacts PRIMARY KEY (owner_user_code, contact_user_code),
  CONSTRAINT fk_contacts_owner   FOREIGN KEY (owner_user_code)   REFERENCES wa.users(user_code),
  CONSTRAINT fk_contacts_contact FOREIGN KEY (contact_user_code) REFERENCES wa.users(user_code)
);
CREATE INDEX ix_contacts_contact ON wa.contacts (contact_user_code);

-- 1.4) Chats (1:1 and group)
CREATE TABLE wa.chats (
  chat_code      CHAR(36) NOT NULL PRIMARY KEY,
  chat_type      CHAR(1)  NOT NULL CHECK (chat_type IN ('D','G')),  -- D:direct, G:group
  title          VARCHAR(200),                                       -- obligatorio si G
  created_by     CHAR(36) NOT NULL,                                  -- user creador
  created_at     TIMESTAMP NOT NULL DEFAULT CURRENT TIMESTAMP,
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50),
  CONSTRAINT fk_chats_creator FOREIGN KEY (created_by) REFERENCES wa.users(user_code)
);
CREATE INDEX ix_chats_type ON wa.chats (chat_type);

-- 1.5) Chat participants
CREATE TABLE wa.chat_participants (
  chat_code      CHAR(36) NOT NULL,
  user_code      CHAR(36) NOT NULL,
  is_admin       SMALLINT  NOT NULL DEFAULT 0 CHECK (is_admin IN (0,1)),
  joined_at      TIMESTAMP NOT NULL DEFAULT CURRENT TIMESTAMP,
  left_at        TIMESTAMP,
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50),
  CONSTRAINT pk_chat_participants PRIMARY KEY (chat_code, user_code),
  CONSTRAINT fk_cp_chat FOREIGN KEY (chat_code) REFERENCES wa.chats(chat_code),
  CONSTRAINT fk_cp_user FOREIGN KEY (user_code) REFERENCES wa.users(user_code)
);
CREATE INDEX ix_cp_user ON wa.chat_participants (user_code);

-- 1.6) Messages (partitioned by date)
CREATE TABLE wa.messages (
  message_code   CHAR(36) NOT NULL PRIMARY KEY,
  chat_code      CHAR(36) NOT NULL,
  sender_user_code CHAR(36) NOT NULL,
  message_type   CHAR(1)  NOT NULL DEFAULT 'T' CHECK (message_type IN ('T','I','V','A','S','C')),
  body_text      CLOB,                 -- null si tiene solo adjunto
  attachment_url VARCHAR(1024),        -- URL en object storage (no binario en DB)
  mime_type      VARCHAR(100),
  reply_to_code  CHAR(36),             -- referencia a otro mensaje
  sent_at        TIMESTAMP NOT NULL DEFAULT CURRENT TIMESTAMP,
  -- Columna generada para partición por día
  message_date   DATE GENERATED ALWAYS AS (DATE(sent_at)) NOT NULL,
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50),
  CONSTRAINT fk_msg_chat   FOREIGN KEY (chat_code)        REFERENCES wa.chats(chat_code),
  CONSTRAINT fk_msg_sender FOREIGN KEY (sender_user_code) REFERENCES wa.users(user_code),
  CONSTRAINT fk_msg_reply  FOREIGN KEY (reply_to_code)    REFERENCES wa.messages(message_code)
)
PARTITION BY RANGE (message_date) (
  PARTITION p2025_06 STARTING FROM ('2025-06-01') ENDING AT ('2025-06-30') INCLUSIVE,
  PARTITION p2025_07 STARTING FROM ('2025-07-01') ENDING AT ('2025-07-31') INCLUSIVE,
  PARTITION p2025_08 STARTING FROM ('2025-08-01') ENDING AT ('2025-08-31') INCLUSIVE,
  PARTITION pmax     ENDING AT (MAXVALUE)
);
CREATE INDEX ix_messages_chat_sent   ON wa.messages (chat_code, sent_at);
CREATE INDEX ix_messages_sender_time ON wa.messages (sender_user_code, sent_at);

-- 1.7) Delivery/Read receipts per recipient
CREATE TABLE wa.message_receipts (
  message_code   CHAR(36) NOT NULL,
  user_code      CHAR(36) NOT NULL,          -- destinatario
  status_code    CHAR(1) NOT NULL CHECK (status_code IN ('S','D','R')),  -- Sent, Delivered, Read
  delivered_at   TIMESTAMP,
  read_at        TIMESTAMP,
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50),
  CONSTRAINT pk_message_receipts PRIMARY KEY (message_code, user_code),
  CONSTRAINT fk_rcpt_message FOREIGN KEY (message_code) REFERENCES wa.messages(message_code),
  CONSTRAINT fk_rcpt_user    FOREIGN KEY (user_code)    REFERENCES wa.users(user_code)
);
CREATE INDEX ix_receipts_user_status ON wa.message_receipts (user_code, status_code, message_code);

-- 1.8) Reactions (emoji)
CREATE TABLE wa.message_reactions (
  message_code   CHAR(36) NOT NULL,
  user_code      CHAR(36) NOT NULL,
  emoji          VARCHAR(32) NOT NULL,     -- guarda el literal del emoji (UTF‑8)
  reacted_at     TIMESTAMP NOT NULL DEFAULT CURRENT TIMESTAMP,
  -- Auditoría
  company_code            INTEGER     NOT NULL DEFAULT 1,
  status                  VARCHAR(1)  NOT NULL DEFAULT '1',
  created_by_user         VARCHAR(50) NOT NULL,
  created_date            TIMESTAMP   NOT NULL DEFAULT CURRENT TIMESTAMP,
  last_modified_by_user   VARCHAR(50),
  last_modified_date      TIMESTAMP,
  version                 INTEGER     NOT NULL DEFAULT 1,
  created_from_ip         VARCHAR(50) NOT NULL,
  updated_from_ip         VARCHAR(50),
  CONSTRAINT pk_message_reactions PRIMARY KEY (message_code, user_code, emoji),
  CONSTRAINT fk_react_message FOREIGN KEY (message_code) REFERENCES wa.messages(message_code),
  CONSTRAINT fk_react_user    FOREIGN KEY (user_code)    REFERENCES wa.users(user_code)
);
CREATE INDEX ix_react_message ON wa.message_reactions (message_code);

-- Nota importante:
--  * Se eliminan todas las cláusulas ON DELETE CASCADE; la inactivación se maneja con STATUS='0'.
--  * Para integridad referencial multi-compañía, validar en aplicación que los COMPANY_CODE
--    coincidan entre padre e hijo.
```

### Comentarios de diseño alineados al estándar

- **PKs `CHAR(36)`** para todas las entidades; uso de `*_code` en lugar de `*_id`.
- **Auditoría completa** con `COMPANY_CODE`, `STATUS`, `CREATED_*`/`LAST_MODIFIED_*`, `VERSION`, `*_FROM_IP`.
- **Soft delete** mediante `STATUS` (no borrado físico).
- **Particionado por fecha** en `wa.messages` para manejar alto volumen.
- **Nombres en inglés y `snake_case`** + comentarios en objetos.

---

## 2) Consultas típicas (OLTP) — ajustadas a `*_code` y `STATUS`

```sql
-- Últimos N mensajes de un chat (usa ix_messages_chat_sent)
SELECT m.message_code, m.sender_user_code, m.message_type, m.body_text, m.attachment_url,
       m.sent_at
FROM   wa.messages AS m
JOIN   wa.chats   AS c ON c.chat_code = m.chat_code
WHERE  m.chat_code = ?
  AND  m.status = '1' AND c.status = '1'
  AND  m.company_code = ?
ORDER BY m.sent_at DESC
FETCH FIRST ? ROWS ONLY;

-- Conteo de no leídos por chat para un usuario
SELECT m.chat_code, COUNT(*) AS unread
FROM   wa.message_receipts r
JOIN   wa.messages m ON m.message_code = r.message_code
JOIN   wa.chats   c ON c.chat_code = m.chat_code
WHERE  r.user_code = ?
  AND  r.status = '1' AND m.status = '1' AND c.status = '1'
  AND  r.company_code = ? AND m.company_code = r.company_code AND c.company_code = r.company_code
  AND  r.status_code <> 'R'
GROUP BY m.chat_code;

-- Mensajes con reacciones por chat en ventana de tiempo
SELECT m.message_code, COUNT(*) AS reactions
FROM   wa.message_reactions r
JOIN   wa.messages m ON m.message_code = r.message_code
WHERE  m.chat_code = ?
  AND  m.sent_at BETWEEN ? AND ?
  AND  m.status = '1' AND r.status = '1'
  AND  m.company_code = ? AND r.company_code = m.company_code
GROUP BY m.message_code
ORDER BY reactions DESC
FETCH FIRST 50 ROWS ONLY;
```

> **EXPLAIN/ANALYZE sugerido**: verifica uso de `ix_messages_chat_sent` y evita _table scans_.

---

## 3) Mantenimiento de particiones (plantilla)

```sql
-- Agregar partición para un nuevo mes (ejemplo Sept 2025)
ALTER TABLE wa.messages
  ADD PARTITION p2025_09 STARTING FROM ('2025-09-01') ENDING AT ('2025-09-30') INCLUSIVE;
```

---

## 4) Edge Function (TypeScript) para resumir hilos con OpenAI (sin drivers nativos)

```ts
export const config = { runtime: "edge" };
import OpenAI from "openai";

const openai = new OpenAI({ apiKey: process.env.OPENAI_API_KEY });

type WireMessage = {
  message_code: string;
  sender_name: string;
  text: string | null;
  sent_at: string; // ISO 8601 (UTC)
};

type SummarizePayload = {
  chatCode: string;
  limit?: number;
  locale?: string;
  companyCode?: number; // default 1
};

export default async function handler(req: Request): Promise<Response> {
  if (req.method !== "POST")
    return new Response("Method Not Allowed", { status: 405 });

  const {
    chatCode,
    limit = 200,
    locale = "es",
    companyCode = 1,
  } = (await req.json()) as SummarizePayload;
  if (!chatCode) return new Response("chatCode requerido", { status: 400 });

  // 1) Obtiene mensajes desde API interna (detrás: Db2)
  const upstream = await fetch(
    `${process.env.MESSAGES_API_BASE}/chats/${chatCode}/messages?limit=${limit}&companyCode=${companyCode}`,
    {
      headers: {
        Authorization: `Bearer ${process.env.INTERNAL_API_TOKEN}`,
        Accept: "application/json",
      },
      cache: "no-store",
    }
  );
  if (!upstream.ok) return new Response("Error upstream", { status: 502 });
  const messages = (await upstream.json()) as WireMessage[];

  // 2) Transcript compacto (solo mensajes activos)
  const transcript = messages
    .filter((m) => (m.text ?? "").trim().length > 0)
    .map(
      (m) =>
        `${m.sent_at} — ${m.sender_name}: ${m
          .text!.replace(/\s+/g, " ")
          .slice(0, 2000)}`
    )
    .join("\n");

  const instructions = locale.startsWith("es")
    ? "Eres un asistente que resume hilos de chat de manera concisa y accionable en español."
    : "You are an assistant that summarizes chat threads concisely with actionable insights in English.";

  const prompt = locale.startsWith("es")
    ? `A partir del siguiente hilo, genera un resumen con:
- TL;DR (máx 5 líneas)
- Participantes y roles
- Decisiones y acuerdos
- Tareas/pendientes con responsables
- Sentimiento general (1 línea)

Texto:

${transcript}`
    : `From the following thread, produce:
- TL;DR (max 5 lines)
- Participants & roles
- Decisions/agreements
- Action items with owners
- Overall sentiment (1 line)

Text:

${transcript}`;

  const resp = await openai.responses.create({
    model: process.env.OPENAI_MODEL || "gpt-4o-mini",
    instructions,
    input: [{ role: "user", content: prompt }],
    temperature: 0.2,
    max_output_tokens: 700,
  });
  // @ts-ignore - helper
  const summary = (resp as any).output_text ?? JSON.stringify(resp);
  return new Response(JSON.stringify({ chatCode, summary }), {
    status: 200,
    headers: { "Content-Type": "application/json" },
  });
}
```

---

## 5) Variante Node (conexión directa Db2) — ajustada a `*_code` + `STATUS`

```ts
import OpenAI from "openai";
import ibmdb from "ibm_db";

const openai = new OpenAI({ apiKey: process.env.OPENAI_API_KEY });

export async function summarizeThreadDirect(
  chatCode: string,
  companyCode = 1,
  limit = 200
) {
  const conn = await ibmdb.open(process.env.DB2_DSN!);
  try {
    const rows = await conn.query(
      `SELECT m.message_code, u.display_name AS sender_name, m.body_text AS text,
              VARCHAR_FORMAT(m.sent_at, 'YYYY-MM-DD HH24:MI:SS') AS sent_at
         FROM wa.messages m
         JOIN wa.users u ON u.user_code = m.sender_user_code
         JOIN wa.chats c ON c.chat_code = m.chat_code
        WHERE m.chat_code = ?
          AND m.status = '1' AND u.status = '1' AND c.status = '1'
          AND m.company_code = ? AND u.company_code = m.company_code AND c.company_code = m.company_code
          AND m.body_text IS NOT NULL
        ORDER BY m.sent_at DESC
        FETCH FIRST ? ROWS ONLY`,
      [chatCode, companyCode, limit]
    );

    const transcript = rows
      .map((r: any) => `${r.SENT_AT} — ${r.SENDER_NAME}: ${r.TEXT}`)
      .join("\n");

    const resp = await openai.responses.create({
      model: process.env.OPENAI_MODEL || "gpt-4o-mini",
      instructions: "Eres un asistente que resume hilos de chat.",
      input: [{ role: "user", content: transcript }],
      temperature: 0.2,
      max_output_tokens: 700,
    });
    // @ts-ignore
    return (resp as any).output_text;
  } finally {
    await conn.close();
  }
}
```

---

## 6) Índices & tuning

- `wa.users(phone_e164)` **UNIQUE** como clave candidata.
- `wa.messages (chat_code, sent_at)` para timeline y paginación.
- `wa.message_receipts (user_code, status_code, message_code)` para no leídos.
- Añade columnas de cobertura (INCLUDE) según consultas más frecuentes.

## 7) Riesgos y mitigaciones

- **Hot partitions** en `messages`: usar almacenamiento rápido y configurar logging.
- **Bloqueos** por lecturas largas: aislar cargas OLTP/analíticas y usar niveles `CS/RS`.
- **No indexable**: evita aplicar funciones sobre `sent_at` en predicados; usa la columna generada `message_date` para filtros por fecha.

## 8) Roles mínimos

```sql
CREATE ROLE wa_app;
CREATE ROLE wa_readonly;

GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.users             TO ROLE wa_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.devices           TO ROLE wa_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.contacts          TO ROLE wa_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.chats             TO ROLE wa_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.chat_participants TO ROLE wa_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.messages          TO ROLE wa_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.message_receipts  TO ROLE wa_app;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE wa.message_reactions TO ROLE wa_app;

GRANT SELECT ON TABLE wa.users, wa.devices, wa.contacts, wa.chats, wa.chat_participants,
             wa.messages, wa.message_receipts, wa.message_reactions TO ROLE wa_readonly;
```

### Notas finales

- Los nombres detallados tipo `SCxxx` para constraints/índices se pueden aplicar una vez que confirmemos **letra de departamento** y **código de sistema** (3 letras). Mientras tanto mantenemos nombres descriptivos y comentarios exhaustivos.
- Si se desea generar los UUIDs en DB, propongo crear UDF/trigger revisado por Core y poblar `*_code` cuando sea `NULL` en `INSERT`.
