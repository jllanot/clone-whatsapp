package ec.com.smx.wp.connector;

import ec.com.kruger.utilitario.loggin.util.AmbienteConstantes;
import ec.com.smx.wp.common.WpRootConstants;
import ec.com.smx.wp.util.AuthorizationUtils;
import ec.com.smx.wp.vo.CompanyVo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

/**
 * Company connector test.
 *
 * @author CWC on 05/08/2024.
 */
@ExtendWith(MockitoExtension.class)
public class CompanyConnectorTest {

    @InjectMocks
    private CompanyConnector companyConnector;

    /**
     * Test.
     */
    @Test
    public void company() {
        CompanyVo expectedCompany = new CompanyVo();
        expectedCompany.setNumeroRuc("1790016919001");
        expectedCompany.setNombreCompania("CORPORACION FAVORITA C.A.");
        expectedCompany.setCodigoCiudad("ECU.UIO");
        String url = AmbienteConstantes.DOMINIO_ACTUAL.concat(WpRootConstants.URL_GET_COMPANY);
        ResponseEntity<CompanyVo> response = ResponseEntity.ok(expectedCompany);
        // Mock rest template
        try (MockedConstruction<RestTemplate> mocked = Mockito.mockConstruction(RestTemplate.class,
            (mock, context) -> {
                Mockito.doReturn(response).when(mock).exchange(
                    url,
                    HttpMethod.POST,
                    new HttpEntity<CompanyVo>(expectedCompany, new HttpHeaders()),
                    new ParameterizedTypeReference<CompanyVo>() {
                    });
            })) {

            // Mock static class AuthorizationUtils
            try (MockedStatic<AuthorizationUtils> utilities = Mockito
                .mockStatic(AuthorizationUtils.class)) {
                utilities.when(() -> AuthorizationUtils.getHeaderBySecret())
                    .thenReturn(new HttpHeaders());

                CompanyVo actualResponse = companyConnector.findUniqueCompany(expectedCompany);

                Assertions.assertEquals(expectedCompany, actualResponse);
            }
        }
    }
}
