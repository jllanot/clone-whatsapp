package ec.com.smx.wp.controller;

import ec.com.kruger.spring.vo.common.BaseResponseVo;
import ec.com.kruger.spring.ws.controller.BaseController;
import ec.com.kruger.ss.model.StorageObject;
import ec.com.smx.wp.connector.IFileConnector;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Class to controller service rest upload files.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/files")
@Lazy
@Tag(name = "File", description = "The files API")
public class FileController extends BaseController {

    @Lazy
    @Autowired
    private IFileConnector fileConnector;

    /**
     * Upload file by SFTP.
     *
     * @param file MultipartFile
     * @return FileVo
     * @throws IOException error
     * @author CWC on 05/08/2024.
     */
    @PostMapping(path = "")
    @Operation(summary = "Upload file by SFTP.")
    public ResponseEntity<BaseResponseVo<Object>> upload(@RequestParam("file") MultipartFile file)
        throws IOException {
        return ResponseEntity.ok(
            BaseResponseVo.builder().data(this.fileConnector.upload(file)).build());
    }

    /**
     * Download file by SFTP.
     *
     * @param keyId id file
     * @return byte[]
     * @throws IOException error
     * @author CWC on 05/08/2024.
     */
    @GetMapping
    @Operation(summary = "Download file by SFTP.")
    public ResponseEntity<byte[]> download(@RequestParam("keyId") String keyId) throws IOException {
        StorageObject storageObject = this.fileConnector.download(keyId);
        if (null == storageObject) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
            "attachment; filename=".concat(storageObject.getName())).body(storageObject.getBytes());
    }
}
