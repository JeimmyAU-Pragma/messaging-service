package com.pragma.notification.application.handler;


import com.pragma.notification.application.dto.request.OrderReadyRequestDto;

public interface INotificationHandler {


void notifyOrderReady(OrderReadyRequestDto dto);

}