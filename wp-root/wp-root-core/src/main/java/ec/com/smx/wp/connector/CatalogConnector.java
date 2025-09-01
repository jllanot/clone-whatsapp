package ec.com.smx.wp.connector;

import ec.com.kruger.spring.vo.common.BaseResponseVo;
import ec.com.kruger.utilitario.loggin.util.AmbienteConstantes;
import ec.com.smx.wp.common.WpRootConstants;
import ec.com.smx.wp.util.AuthorizationUtils;
import ec.com.smx.wp.vo.CatalogVo;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * Catalog connector implementation.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Lazy
@Component
public class CatalogConnector implements ICatalogConnector {

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CatalogVo> getCatalogs(String catalogType) {
        String url = AmbienteConstantes.DOMINIO_ACTUAL.concat(WpRootConstants.URL_GET_CATALOG_LIST)
            .concat(catalogType);
        HttpHeaders headers = AuthorizationUtils.getHeaderBySecret();
        final HttpEntity<BaseResponseVo> httpEntity = new HttpEntity<>(headers);
        ResponseEntity<BaseResponseVo> response = new RestTemplate().exchange(
            url,
            HttpMethod.GET,
                httpEntity,
            new ParameterizedTypeReference<>() {
            });
        return (List<CatalogVo>) response.getBody().getData();
    }
}
