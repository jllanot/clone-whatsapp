package ec.com.smx.wp.controller;

import ec.com.kruger.spring.ws.controller.test.MockMvcControllerBaseTest;
import ec.com.smx.wp.service.IPersonService;
import ec.com.smx.wp.vo.PersonVo;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.restdocs.RestDocumentationContextProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.io.Serial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@ExtendWith(SpringExtension.class)
class PersonControllerTest extends MockMvcControllerBaseTest {
    private final Faker faker = new Faker();
    private  static final String UNSUPPORTED_OPERATION = "Operación no soportada";

    @InjectMocks
    private PersonController controller;

    @Mock
    private IPersonService service;

    @BeforeEach
    public void setup(RestDocumentationContextProvider provider) throws Exception {
        super.setUpBase(controller, provider);
    }

    @Test
    void testFindById() throws Exception {
        PersonVo personEntity = PersonVo.builder()
            .firstName(faker.name().firstName())
            .lastName(faker.name().lastName())
            .documentNumber(faker.number().digits(10))
            .build();
        when(this.service.findById(any(String.class))).thenReturn(personEntity);

        mockMvc.perform(get("/wpServices/api/v1/persons/id").contextPath("/wpServices")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andDo(MockMvcResultHandlers.print());
        verify(service, times(1)).findById("id");
    }

    @Test
    void testSave() throws Exception {
        PersonVo person = PersonVo.builder()
            .firstName(faker.name().firstName())
            .lastName(faker.name().lastName())
            .email("pruebaEmail@gmail.com")
            .documentNumber("0930148465")
            .build();
        when(this.service.exist(person.getDocumentNumber())).thenReturn(true);
        mockMvc.perform(post("/wpServices/api/v1/persons").contextPath("/wpServices")
                .content(objectMapper.writeValueAsString(person))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andDo(MockMvcResultHandlers.print());
    }

    @Test
    void testUpdate() throws Exception {
        loginKeyCloak();
        PersonVo person = PersonVo.builder()
            .personId("1025")
            .firstName("SANTY")
            .lastName(faker.name().lastName())
            .documentNumber("0930148465")
            .email("pruebaEmail@gmail.com")
            .lastModifiedByUser("FRM0")
            .lastModifiedDate(new Date())
            .build();
        when(this.service.update(any(PersonVo.class))).thenReturn(person);

        mockMvc.perform(put("/wpServices/api/v1/persons").contextPath("/wpServices")
                .content(objectMapper.writeValueAsString(person))
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andDo(MockMvcResultHandlers.print());
        ArgumentCaptor<PersonVo> personCaptor = ArgumentCaptor.forClass(PersonVo.class);
        verify(service, times(1)).update(personCaptor.capture());

    }

    @Test
    void testDelete() throws Exception {

        mockMvc.perform(delete("/wpServices/api/v1/persons/id").contextPath("/wpServices")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andDo(MockMvcResultHandlers.print());
        verify(service, times(1)).delete("id");
    }

    public void loginKeyCloak() {
        final String KEY = "service-account-";
        Authentication auth = new Authentication() {
            /**
             * serialVersionUID.
             */
            @Serial
            private static final long serialVersionUID = 1L;

            @Override
            public String getName() {
                return KEY.concat("FRM0").concat(KEY).concat("0919546150");
            }

            @Override
            public boolean isAuthenticated() {
                return true;
            }

            @Override
            public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
                throw new UnsupportedOperationException(UNSUPPORTED_OPERATION);
            }

            @Override
            public Object getPrincipal() {
                return null;
            }

            @Override
            public Object getDetails() {
                return null;
            }

            @Override
            public Object getCredentials() {
                return null;
            }

            @Override
            public Collection<? extends GrantedAuthority> getAuthorities() {
                List<GrantedAuthority> authorities = new ArrayList<>();
                authorities.add(new SimpleGrantedAuthority("ADMIN"));
                return authorities;
            }
        };
        SecurityContextHolder.getContext().setAuthentication(auth);
    }

}
