package com.pragma.notification.application.handler.impl;

import com.pragma.notification.application.dto.request.OrderReadyRequestDto;
import com.pragma.notification.application.handler.INotificationHandler;
import com.pragma.notification.application.mapper.INotificationRequestMapper;
import com.pragma.notification.domain.usecase.NotifyOrderReadyUseCase;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Service
@Component
public class NotificationHandler  implements INotificationHandler {
    private final NotifyOrderReadyUseCase useCase;
    private final INotificationRequestMapper mapper;

    public NotificationHandler(NotifyOrderReadyUseCase useCase, INotificationRequestMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    public void notifyOrderReady(OrderReadyRequestDto dto) {
        useCase.notifyOrderReady(mapper.toCommand(dto));
    }

}


