package ec.com.smx.wp.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

/**
 * Parameters entity.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "SCSPETPARAMETRO")
public class ParametersEntity {

    @Id
    @Column(name = "CODIGOPARAMETRO")
    private String parameterCode;

    @Column(name = "CODIGOCOMPANIA")
    private Integer companyCode;

    @Column(name = "DESCRIPCIONPARAMETRO")
    private String parameterDescription;

    @Column(name = "VALORPARAMETRO")
    private String parameterValue;

    @Column(name = "GRUPOSISTEMA")
    private String systemGroup;

    @Column(name = "ESTADO")
    private String parameterStatus;

    @Column(name = "USUARIOREGISTRO")
    private String registerUser;

    @Column(name = "FECHAREGISTRO")
    private Date registerDate;

    @Column(name = "USUARIOMODIFICACION")
    private String modifiderUser;

    @Column(name = "FECHAMODIFICACION")
    private Date modifiderDate;

}
