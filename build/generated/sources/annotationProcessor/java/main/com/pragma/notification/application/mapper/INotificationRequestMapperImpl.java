package com.pragma.notification.application.mapper;

import com.pragma.notification.application.dto.request.OrderReadyRequestDto;
import com.pragma.notification.domain.model.OrderReadyCommand;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-13T18:15:55-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-7.5.jar, environment: Java 17.0.15 (Microsoft)"
)
@Component
public class INotificationRequestMapperImpl implements INotificationRequestMapper {

    @Override
    public OrderReadyCommand toCommand(OrderReadyRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Long orderId = null;
        Long customerId = null;
        String pin = null;

        orderId = dto.orderId();
        customerId = dto.customerId();
        pin = dto.pin();

        OrderReadyCommand orderReadyCommand = new OrderReadyCommand( orderId, customerId, pin );

        return orderReadyCommand;
    }
}
