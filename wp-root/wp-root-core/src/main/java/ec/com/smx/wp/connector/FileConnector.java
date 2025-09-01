package ec.com.smx.wp.connector;

import ec.com.kruger.ftp.enums.DataTransferType;
import ec.com.kruger.ss.ISimpleStorageClient;
import ec.com.kruger.ss.SimpleStorageClient;
import ec.com.kruger.ss.model.Context;
import ec.com.kruger.ss.model.Folder;
import ec.com.kruger.ss.model.StorageObject;
import ec.com.smx.wp.common.WpRootConstants;
import ec.com.smx.wp.vo.FileVo;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * File connector implementation.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Lazy
@Component
public class FileConnector implements IFileConnector {

    /**
     * {@inheritDoc}
     */
    @Override
    public FileVo upload(MultipartFile file) throws IOException {
        Context defaultContext = new Context(WpRootConstants.CONTEXT);
        Folder folder = new Folder(WpRootConstants.FOLDER);
        ISimpleStorageClient storageClient = SimpleStorageClient.builder()
            .setContext(defaultContext).setFolder(folder)
            .setDataTransferType(DataTransferType.DEFAULT)
            .setGrouper(() -> LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
            .build();
        StorageObject result = storageClient.putObject(file.getOriginalFilename(),
            file.getInputStream());
        return FileVo.builder().fileName(file.getOriginalFilename())
            .contentType(file.getContentType()).keyId(result.getKeyId()).build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StorageObject download(String keyId) throws IOException {
        ISimpleStorageClient storageClient = SimpleStorageClient.builder()
            .setDataTransferType(DataTransferType.BINARY).build();
        return storageClient.getObject(keyId);
    }
}
