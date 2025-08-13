package com.pragma.notification.infrastructure.configuration;

import com.pragma.notification.domain.spi.ISmsSenderPort;
import com.pragma.notification.domain.spi.IUserPersistencePort;
import com.pragma.notification.domain.usecase.NotifyOrderReadyUseCase;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    @Bean
    public NotifyOrderReadyUseCase notifyOrderReadyUseCase(
            ISmsSenderPort smsSenderPort,
            IUserPersistencePort userPersistencePort
    ) {
        return new NotifyOrderReadyUseCase( userPersistencePort,smsSenderPort);
    }


}