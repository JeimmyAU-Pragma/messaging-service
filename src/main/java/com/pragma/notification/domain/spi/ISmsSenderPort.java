package com.pragma.notification.domain.spi;

public interface ISmsSenderPort {
    void sendSms(String e164PhoneNumber, String message);
}