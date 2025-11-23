package co.edu.udec.congresistas.infrastructure.config;

import co.edu.udec.congresistas.application.services.CongresistaService;
import co.edu.udec.congresistas.domain.ports.inbound.CongresistaServicePort;
import co.edu.udec.congresistas.domain.ports.outbound.CongresistaPersistencePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public CongresistaServicePort congresistaService(CongresistaPersistencePort persistencePort) {
        return new CongresistaService(persistencePort);
    }
}
