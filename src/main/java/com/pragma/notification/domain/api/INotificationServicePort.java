package com.pragma.notification.domain.api;


import com.pragma.notification.domain.model.OrderReadyCommand;

public interface INotificationServicePort {

    void notifyOrderReady(OrderReadyCommand command);

}