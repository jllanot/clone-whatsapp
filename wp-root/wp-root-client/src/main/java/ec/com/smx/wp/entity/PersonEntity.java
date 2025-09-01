package ec.com.smx.wp.entity;

import ec.com.kruger.spring.orm.entity.AbstractBaseAuditableLockingIp;
import ec.com.smx.frameworkv2.security.view.UserView;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.io.Serial;

/**
 * Person entity.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "KSSEGTPERSONEXAMPLE")
public class PersonEntity extends AbstractBaseAuditableLockingIp<UserView, String> {

    @Serial
    private static final long serialVersionUID = 2L;

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "PERSON_CODE")
    private String personId;

    @Column(name = "DOCUMENT_NUMBER")
    private String documentNumber;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "EMAIL")
    private String email;

    /**
     * Get entity id.
     */
    @Override
    public String getId() {
        return this.personId;
    }
}
