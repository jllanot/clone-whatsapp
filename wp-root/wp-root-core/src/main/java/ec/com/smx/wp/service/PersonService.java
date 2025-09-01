package ec.com.smx.wp.service;

import ec.com.kruger.spring.service.jpa.BaseService;
import ec.com.smx.wp.entity.PersonEntity;
import ec.com.smx.wp.repository.IPersonRepository;
import ec.com.smx.wp.util.ProjectUtil;
import ec.com.smx.wp.vo.PersonVo;
import ec.com.smx.wp.vo.common.FilterVo;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Person service implementation.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Lazy
@Service
public class PersonService extends BaseService<PersonEntity, IPersonRepository> implements
    IPersonService {

    /**
     * Constructor with dependencies.
     *
     * @param repository The repository to inject
     */
    public PersonService(IPersonRepository repository) {
        super(repository);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<PersonVo> list() {
        return this.repository.list();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Page<PersonVo> findByFilter(FilterVo request, Integer companyId) {
        return this.repository.findByFilter(request, companyId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public PersonVo findById(String id) {
        return this.repository.findByCode(id);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void save(PersonVo personVo) {
        PersonEntity personEntity = ProjectUtil.convert(personVo, PersonEntity.class);
        this.repository.save(personEntity);
        personVo.setPersonId(personEntity.getPersonId());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public PersonVo update(PersonVo personVo) {
        return this.repository.updateValues(personVo);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void delete(String personId) {
        this.repository.updateStatus(personId, Boolean.FALSE);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Boolean exist(String documentNumber) {
        return this.repository.exist(documentNumber);
    }
}
