package ec.com.smx.wp.service;

import ec.com.smx.wp.connector.ICompanyConnector;
import ec.com.smx.wp.vo.CompanyVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * Company service implementation.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Lazy
@Service
public class CompanyService implements ICompanyService {


    @Autowired
    private ICompanyConnector companyConnector;

    /**
     * {@inheritDoc}
     */
    @Override
    public CompanyVo findUniqueCompany(CompanyVo request) {
        return companyConnector.findUniqueCompany(request);
    }

}
