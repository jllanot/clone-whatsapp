package ec.com.smx.wp.service;

import ec.com.smx.wp.connector.ICatalogConnector;
import ec.com.smx.wp.vo.CatalogVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Catalog service implementation.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Lazy
@Service
public class CatalogService implements ICatalogService {

    @Autowired
    private ICatalogConnector catalogConnector;

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CatalogVo> getCatalogs(String catalogType) {
        return this.catalogConnector.getCatalogs(catalogType);
    }


}
