package com.pragma.notification.domain.usecase;

import com.pragma.notification.domain.api.INotificationServicePort;
import com.pragma.notification.domain.exception.DomainException;
import com.pragma.notification.domain.model.OrderReadyCommand;
import com.pragma.notification.domain.model.UserContactModel;
import com.pragma.notification.domain.spi.ISmsSenderPort;
import com.pragma.notification.domain.spi.IUserPersistencePort;

public class NotifyOrderReadyUseCase implements INotificationServicePort {
    private final IUserPersistencePort userClientPort;
    private final ISmsSenderPort smsSenderPort;

    public NotifyOrderReadyUseCase(IUserPersistencePort userClientPort, ISmsSenderPort smsSenderPort) {
        this.userClientPort = userClientPort;
        this.smsSenderPort = smsSenderPort;
    }

    @Override
    public void notifyOrderReady(OrderReadyCommand command) {
        if (command.orderId() == null || command.customerId() == null || command.pin() == null) {
            throw new DomainException("orderId, customerId y pin son obligatorios");
        }
        UserContactModel user = userClientPort.findPhoneByUserId(command.customerId())
                .orElseThrow(() -> new DomainException("No se encontró teléfono para el cliente " + command.customerId()));

        String phone = user.getPhoneNumber();

        String message = "Tu pedido #" + command.orderId()
                + " está LISTO. Tu PIN de reclamo es: " + command.pin();

        smsSenderPort.sendSms(phone, message);
    }


}