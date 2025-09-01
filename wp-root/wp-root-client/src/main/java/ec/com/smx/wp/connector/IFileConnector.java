package ec.com.smx.wp.connector;

import ec.com.kruger.ss.model.StorageObject;
import ec.com.smx.wp.vo.FileVo;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * File Connector specification.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public interface IFileConnector {

    /**
     * Upload file by SFTP.
     *
     * @param file MultipartFile
     * @return FileVo
     */
    FileVo upload(MultipartFile file) throws IOException;

    /**
     * Download file by SFTP.
     *
     * @param keyId id
     * @return StorageObject
     */
    StorageObject download(String keyId) throws IOException;
}
