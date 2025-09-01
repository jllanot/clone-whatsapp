package ec.com.smx.wp.repository;

import ec.com.kruger.spring.orm.repository.IQueryDslBaseRepository;
import ec.com.smx.wp.entity.ParametersEntity;
import ec.com.smx.wp.vo.ParameterVo;
import ec.com.smx.wp.vo.common.FilterVo;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Parameters repository specification.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public interface IParametersRepository extends IQueryDslBaseRepository<ParametersEntity> {

    /**
     * Get list of parameters by filter and paginated.
     *
     * @param request FilterVo.
     * @param companycode company Id
     * @param systemGroup system Code
     * @return Page ParametersEntity
     */
    Page<ParametersEntity> findByFilter(FilterVo request, Integer companycode, String systemGroup);

    /**
     * Verify existing parameters.
     *
     * @param parameterCode Parameters Code
     * @param companyId Parameters Company Id
     * @param systemGroup Parameters System Code
     * @return Boolean
     */
    Boolean exist(String parameterCode, Integer companyId);

    /**
     * Get parameter.
     *
     * @param parameterCode Parameters Code
     * @param companyId Parameters Company Id
     * @param systemGroup Parameters System Code
     * @return ParametersEntity
     */
    ParametersEntity findById(String parameterCode, Integer companyId, String systemGroup);

    /**
     * Update Parameter.
     *
     * @param parameterVo Parameters Object
     * @return ParameterVo updated in DB
     */
    void updateValues(ParameterVo parameterVo);

    /**
     * Update status parameter.
     *
     * @param parameterCode Parameters Code
     * @param companyCode Parameters Company Id
     * @param systemGroup Parameters System Code
     * @return status status
     */
    void updateStatus(String parameterCode, Integer companyCode, String systemGroup);

    /**
     * Find persons active list.
     *
     * @return An array of persons
     */
    List<ParameterVo> list();
}
