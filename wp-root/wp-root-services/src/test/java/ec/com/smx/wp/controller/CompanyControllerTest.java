package ec.com.smx.wp.controller;

import ec.com.kruger.spring.ws.controller.test.MockMvcControllerBaseTest;
import ec.com.smx.wp.service.ICompanyService;
import ec.com.smx.wp.vo.CompanyVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.restdocs.RestDocumentationContextProvider;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith({MockitoExtension.class, SpringExtension.class})
class CompanyControllerTest extends MockMvcControllerBaseTest {

    @InjectMocks
    private CompanyController controller;

    @Mock
    private ICompanyService companyService;

    @BeforeEach
    public void setup(RestDocumentationContextProvider provider) throws Exception {
        super.setUpBase(controller, provider);
    }

    @Test
    void testFindUniqueCompany() throws Exception {
        CompanyVo request = new CompanyVo();
        request.setCodigoCompania(1);
        request.setNumeroRuc("1790016919001");
        request.setCodigoCiudad("ECU.UIO");

        mockMvc.perform(get("/wpServices/api/v1/inet/companies").contextPath("/wpServices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());
        verify(companyService, times(1)).findUniqueCompany(request);
    }
}
