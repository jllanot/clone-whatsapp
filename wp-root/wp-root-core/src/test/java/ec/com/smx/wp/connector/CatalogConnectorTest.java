package ec.com.smx.wp.connector;

import java.util.ArrayList;
import java.util.List;

import ec.com.kruger.spring.vo.common.BaseResponseVo;
import ec.com.kruger.utilitario.loggin.util.AmbienteConstantes;
import ec.com.smx.wp.common.WpRootConstants;
import ec.com.smx.wp.util.AuthorizationUtils;
import ec.com.smx.wp.vo.CatalogId;
import ec.com.smx.wp.vo.CatalogVo;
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
 * Catalog connector test.
 *
 * @author CWC on 05/08/2024.
 */
@ExtendWith(MockitoExtension.class)
public class CatalogConnectorTest {

    @InjectMocks
    private CatalogConnector catalogConnector;

    /**
     * Test.
     */
    @Test
    public void testGetCatalogList() {
        List<CatalogVo> expectedResponseCatalog = new ArrayList<>();
        CatalogId id = new CatalogId("1",1);
        expectedResponseCatalog.add(CatalogVo.builder().id(id).build());
        BaseResponseVo responseBase = BaseResponseVo.builder().data(expectedResponseCatalog).build();
        ResponseEntity<BaseResponseVo> response = ResponseEntity.ok(responseBase);
        String url = AmbienteConstantes.DOMINIO_ACTUAL.concat(WpRootConstants.URL_GET_CATALOG_LIST)
            .concat("1");
        try (MockedConstruction<RestTemplate> mocked = Mockito.mockConstruction(RestTemplate.class,
            (mock, context) -> {
                Mockito.doReturn(response).when(mock).exchange(
                    url,
                    HttpMethod.GET,
                        new HttpEntity<BaseResponseVo>(new HttpHeaders()),
                    new ParameterizedTypeReference<BaseResponseVo>() {
                    });
            })) {

            // Mock static class AuthorizationUtils
            try (MockedStatic<AuthorizationUtils> utilities = Mockito
                    .mockStatic(AuthorizationUtils.class)) {
                utilities.when(() -> AuthorizationUtils.getHeaderBySecret())
                        .thenReturn(new HttpHeaders());

                List<CatalogVo> actualResponse = catalogConnector.getCatalogs("1");

                Assertions.assertEquals(expectedResponseCatalog, actualResponse);
            }

        }
    }
}
