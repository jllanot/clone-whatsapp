package ec.com.smx.wp.service;

import ec.com.kruger.spring.service.IBaseService;
import ec.com.smx.wp.entity.PersonEntity;
import ec.com.smx.wp.vo.PersonVo;
import ec.com.smx.wp.vo.common.FilterVo;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Person services specification.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public interface IPersonService extends IBaseService<PersonEntity> {

    /**
     * Find persons active list.
     *
     * @return An array of person
     */
    List<PersonVo> list();

    /**
     * Get list of persons by filter and paginated.
     *
     * @param request FilterVo
     * @param companyId company Id
     * @return Page PersonVo
     */
    Page<PersonVo> findByFilter(FilterVo request, Integer companyId);

    /**
     * Find person by id.
     *
     * @param id Person id
     * @return PersonVo person
     */
    PersonVo findById(String id);

    /**
     * Save Person.
     *
     * @param personVo Person Object
     */
    void save(PersonVo personVo);

    /**
     * Update Person.
     *
     * @param personVo person Object
     * @return PersonVo updated in DB
     */
    PersonVo update(PersonVo personVo);

    /**
     * Delete person by Id.
     *
     * @param personId An person Id
     */
    void delete(String personId);


    /**
     * Verify existing person.
     *
     * @param documentNumber document number
     * @return Boolean
     */
    Boolean exist(String documentNumber);
}
