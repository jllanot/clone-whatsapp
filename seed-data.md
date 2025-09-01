# WhatsApp‑clone (Db2) — Esquema base + Edge function (ajustado a Estándares CF + Inserts de ejemplo)

---

## 1) DDL: esquema lógico (IBM Db2) con estándares

_(Ya definido en la versión previa — no repetido aquí para claridad)_

---

## 2) Inserts de datos de ejemplo

> Cumplen los estándares: `*_code` en lugar de `*_id`, `CHAR(36)` como UUID v4 simulados, campos auditores completos (`COMPANY_CODE=1`, `STATUS='1'`, usuarios técnicos de prueba, IP de ejemplo). Se usan funciones `SYSUUID` de Db2 para ilustrar generación de UUID cuando aplique.

```sql
-- Usuarios de ejemplo
INSERT INTO wa.users (
  user_code, phone_e164, display_name, status_message, avatar_url,
  company_code, status, created_by_user, created_date,
  last_modified_by_user, last_modified_date, version,
  created_from_ip, updated_from_ip
) VALUES
  (SYSUUID(), '+593999111111', 'Alice', 'Disponible', 'https://cdn.example.com/avatar/alice.png',
   1, '1', 'SYSADMIN', CURRENT TIMESTAMP, NULL, NULL, 1, '127.0.0.1', NULL),
  (SYSUUID(), '+593999222222', 'Bob', 'Trabajando', 'https://cdn.example.com/avatar/bob.png',
   1, '1', 'SYSADMIN', CURRENT TIMESTAMP, NULL, NULL, 1, '127.0.0.1', NULL),
  (SYSUUID(), '+593999333333', 'Charlie', 'En reunión', 'https://cdn.example.com/avatar/charlie.png',
   1, '1', 'SYSADMIN', CURRENT TIMESTAMP, NULL, NULL, 1, '127.0.0.1', NULL);

-- Dispositivos
INSERT INTO wa.devices (
  device_code, user_code, platform, device_label, push_token, last_seen_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT SYSUUID(), u.user_code, 'ios', 'iPhone 15 Pro', 'push-token-111', CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.users u WHERE u.display_name = 'Alice';

INSERT INTO wa.devices (
  device_code, user_code, platform, device_label, push_token, last_seen_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT SYSUUID(), u.user_code, 'android', 'Pixel 8', 'push-token-222', CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.users u WHERE u.display_name = 'Bob';

-- Contactos de Alice (tiene a Bob y Charlie)
INSERT INTO wa.contacts (
  owner_user_code, contact_user_code, alias,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT ua.user_code, ub.user_code, 'Bobi',
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.users ua, wa.users ub
WHERE ua.display_name = 'Alice' AND ub.display_name = 'Bob';

INSERT INTO wa.contacts (
  owner_user_code, contact_user_code, alias,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT ua.user_code, uc.user_code, 'Charly',
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.users ua, wa.users uc
WHERE ua.display_name = 'Alice' AND uc.display_name = 'Charlie';

-- Chat directo entre Alice y Bob
INSERT INTO wa.chats (
  chat_code, chat_type, title, created_by, created_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT SYSUUID(), 'D', NULL, ua.user_code, CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.users ua WHERE ua.display_name = 'Alice';

-- Participantes del chat directo
INSERT INTO wa.chat_participants (
  chat_code, user_code, is_admin, joined_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT c.chat_code, u.user_code, 1, CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.chats c JOIN wa.users u ON u.display_name = 'Alice'
WHERE c.chat_type = 'D';

INSERT INTO wa.chat_participants (
  chat_code, user_code, is_admin, joined_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT c.chat_code, u.user_code, 0, CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.chats c JOIN wa.users u ON u.display_name = 'Bob'
WHERE c.chat_type = 'D';

-- Mensajes de ejemplo
INSERT INTO wa.messages (
  message_code, chat_code, sender_user_code, message_type, body_text, sent_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT SYSUUID(), c.chat_code, ua.user_code, 'T', 'Hola Bob, ¿cómo vas?', CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.chats c, wa.users ua
WHERE c.chat_type = 'D' AND ua.display_name = 'Alice';

INSERT INTO wa.messages (
  message_code, chat_code, sender_user_code, message_type, body_text, sent_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT SYSUUID(), c.chat_code, ub.user_code, 'T', 'Todo bien Alice, gracias!', CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.chats c, wa.users ub
WHERE c.chat_type = 'D' AND ub.display_name = 'Bob';

-- Recibos de lectura
INSERT INTO wa.message_receipts (
  message_code, user_code, status_code, delivered_at, read_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT m.message_code, ub.user_code, 'R', CURRENT TIMESTAMP, CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.messages m, wa.users ub
WHERE m.body_text LIKE 'Hola Bob%' AND ub.display_name = 'Bob';

-- Reacciones
INSERT INTO wa.message_reactions (
  message_code, user_code, emoji, reacted_at,
  company_code, status, created_by_user, created_date, version, created_from_ip
)
SELECT m.message_code, ub.user_code, '👍', CURRENT TIMESTAMP,
       1, '1', 'SYSADMIN', CURRENT TIMESTAMP, 1, '127.0.0.1'
FROM wa.messages m, wa.users ub
WHERE m.body_text LIKE 'Hola Bob%' AND ub.display_name = 'Bob';
```

---

## 3) Notas

- Los inserts usan `SYSUUID()` (Db2 LUW 11.5+) como generador de UUID v4. En ambientes previos, reemplázalo por valores manuales o UDF aprobada por Core.
- Cada insert llena **campos auditores** conforme a los estándares【59†source】.
- Datos de ejemplo: 3 usuarios (Alice, Bob, Charlie), 1 chat directo Alice↔Bob, 2 mensajes, recibos y reacción.
- Se pueden ampliar con chats grupales, múltiples dispositivos y más mensajes para pruebas de volumen.
