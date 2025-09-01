package ec.com.smx.wp.service;

import ec.com.kruger.spring.service.IBaseService;
import ec.com.smx.wp.entity.ParametersEntity;
import ec.com.smx.wp.vo.ParameterVo;
import ec.com.smx.wp.vo.common.FilterVo;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Parameters services specification.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public interface IParametersService extends IBaseService<ParametersEntity> {

    /**
     * Get list of parameters by filter and paginated.
     *
     * @param request FilterVo
     * @param companyCode company code
     * @return Page ParametersEntity
     */
    Page<ParametersEntity> findByFilter(FilterVo request, Integer companyCode);


    /**
     * Verify existing parameter.
     *
     * @param parameterCode Parameter Code
     * @param companyId Parameter Company id
     * @return Boolean
     */
    Boolean exist(String parameterCode, Integer companyId);

    /**
     * Save parameters.
     *
     * @param parameterVo ParameterVo Object
     */
    void createParameter(ParameterVo parameterVo);

    /**
     * Update parameters.
     *
     * @param parameterVo parameters Object
     * @return ParameterVo updated in DB
     */
    void update(ParameterVo parameterVo);

    /**
     * Delete parameters by Id.
     *
     * @param parameterCode An parameter Code
     * @param companyCode An parameter Company id
     */
    void delete(String parameterCode, Integer companyCode);

    /**
     * Find persons active list.
     *
     * @return An array of person
     */
    List<ParameterVo> list();
}



