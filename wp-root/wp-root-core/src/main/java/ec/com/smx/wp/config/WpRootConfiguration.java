package ec.com.smx.wp.config;

import ec.com.kruger.spring.orm.jpa.config.SecurityAuditListenerConfig;
import ec.com.smx.frameworkv2.security.view.UserView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

/**
 * WpRoot spring configuration.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@EntityScan(basePackageClasses = UserView.class, basePackages = "ec.com.smx.wp.entity")
@EnableJpaRepositories(basePackages = "ec.com.smx.wp.repository")
@ComponentScan(basePackages = "ec.com.smx.wp")
@Configuration
@EnableTransactionManagement
@Import(SecurityAuditListenerConfig.class)
public class WpRootConfiguration {

    /**
     * <p>
     * transactionManager.
     * </p>
     *
     * @param emf a {@link EntityManagerFactory} object.
     * @return a {@link org.springframework.transaction.PlatformTransactionManager} object.
     */
    @Bean
    @Autowired
    public PlatformTransactionManager jpaTransactionManager(EntityManagerFactory emf) {
        JpaTransactionManager txManager = new JpaTransactionManager();
        txManager.setEntityManagerFactory(emf);
        return txManager;
    }

}
