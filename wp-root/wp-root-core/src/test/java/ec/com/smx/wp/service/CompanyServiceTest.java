package ec.com.smx.wp.service;

import ec.com.smx.wp.connector.ICompanyConnector;
import ec.com.smx.wp.vo.CompanyVo;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Company service test.
 *
 * @author CWC on 05/08/2024.
 */
@ExtendWith(MockitoExtension.class)
@Slf4j
public class CompanyServiceTest {


    @InjectMocks
    private CompanyService companyService;

    @Mock
    private ICompanyConnector companyConnector;

    /**
     * Test.
     */
    @Test
    public void testFindUniqueCompany() {
        CompanyVo request = new CompanyVo();
        request.setCodigoCompania(1);
        request.setNumeroRuc("1790016919001");
        request.setCodigoCiudad("ECU.UIO");
        Assertions.assertNull(companyService.findUniqueCompany(request));
    }
}
