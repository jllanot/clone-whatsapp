package ec.com.smx.wp.connector;

import ec.com.smx.wp.vo.CompanyVo;

/**
 * Company Connector specification.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public interface ICompanyConnector {

    /**
     * Find company.
     *
     * @param request CompanyVo
     * @return CompanyVo
     */
    CompanyVo findUniqueCompany(CompanyVo request);

}
