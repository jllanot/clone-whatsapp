package ec.com.smx.wp.connector;

import ec.com.smx.wp.vo.CatalogVo;
import java.util.List;

/**
 * Catalog Service specification.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public interface ICatalogConnector {

    /**
     * Find list catalog by Type.
     *
     * @return An array of CatalogVo
     */
    List<CatalogVo> getCatalogs(String catalogType);

}
