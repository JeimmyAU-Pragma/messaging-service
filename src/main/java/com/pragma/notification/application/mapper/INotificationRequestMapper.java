package com.pragma.notification.application.mapper;

import com.pragma.notification.application.dto.request.OrderReadyRequestDto;
import com.pragma.notification.domain.model.OrderReadyCommand;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface INotificationRequestMapper {
    OrderReadyCommand toCommand(OrderReadyRequestDto dto);
}
