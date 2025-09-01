package ec.com.smx.wp.service;

import ec.com.smx.wp.vo.CompanyVo;

/**
 * Company Service specification.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public interface ICompanyService {

    /**
     * Find company.
     *
     * @param request CompanyVo
     * @return CompanyVo
     */
    CompanyVo findUniqueCompany(CompanyVo request);

}
