package ec.com.smx.wp;

import ec.com.kruger.security.sso.spring.config.SecurityConfig;
import ec.com.kruger.security.sso.spring.config.SwaggerConfig;
import ec.com.kruger.spring.ws.config.WebConfig;
import ec.com.smx.wp.config.WpRootConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Arrays;
import java.util.Objects;

/**
 * Main class to run spring boot app.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0.0
 * @since 1.0.0
 */
@SpringBootApplication(scanBasePackages = "ec.com.smx.wp")
@Import({SecurityConfig.class, WebConfig.class, WpRootConfiguration.class, SwaggerConfig.class})
@Slf4j
public class WpRootSpringBootApplication extends SpringBootServletInitializer implements WebMvcConfigurer {

    /**
     * Main method App
     *
     * @param args The args
     */
    public static void main(String... args) {
        try {
            SpringApplication app = new SpringApplication(WpRootSpringBootApplication.class);
            app.run(args);
        } catch (Exception throwable) {
            if (!Objects.equals(throwable.getClass().getName(), "org.springframework.boot.devtools.restart.SilentExitExceptionHandler$SilentExitException") && log.isErrorEnabled()) {
                log.error("********************************Ha ocurrido una exception****************************");
                log.error("Exception: {}", throwable.toString());
                log.error("Root Cause: {}", ExceptionUtils.getRootCause(throwable).toString());
            }
        }
    }

    /**
     * commandLineRunner.
     *
     * @param ctx the ctx
     * @return CommandLineRunner instance
     */
    @Bean
    public CommandLineRunner commandLineRunner(ListableBeanFactory ctx) {
        if (log.isDebugEnabled()) {
            log.debug("Beans Loaded by Spring Boot:{}", ctx.getBeanDefinitionCount());
        }
        return args -> {
            if (log.isDebugEnabled()) {
                String[] beanNames = ctx.getBeanDefinitionNames();
                Arrays.sort(beanNames);
                for (String beanName : beanNames) {
                    log.debug("Bean:{}", beanName);
                }
            }
        };
    }

    /**
     * Add cross
     *
     * @param registry The registry
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
