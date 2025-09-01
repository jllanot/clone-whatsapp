package ec.com.smx.wp.connector;

import ec.com.kruger.utilitario.loggin.util.AmbienteConstantes;
import ec.com.smx.wp.common.WpRootConstants;
import ec.com.smx.wp.util.AuthorizationUtils;
import ec.com.smx.wp.vo.CompanyVo;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * Company connector implementation.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Lazy
@Component
public class CompanyConnector implements ICompanyConnector {

    /**
     * {@inheritDoc}
     */
    @Override
    public CompanyVo findUniqueCompany(CompanyVo request) {
        String url = AmbienteConstantes.DOMINIO_ACTUAL.concat(WpRootConstants.URL_GET_COMPANY);
        HttpHeaders headers = AuthorizationUtils.getHeaderBySecret();
        final HttpEntity<CompanyVo> httpEntity = new HttpEntity<>(request, headers);
        ResponseEntity<CompanyVo> response = new RestTemplate().exchange(
            url,
            HttpMethod.POST,
            httpEntity,
            new ParameterizedTypeReference<>() {});
        return response.getBody();
    }
}
