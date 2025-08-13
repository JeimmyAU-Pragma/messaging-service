package com.pragma.notification.infrastructure.out.sms;


import com.pragma.notification.domain.spi.ISmsSenderPort;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class TwilioSmsSenderAdapter implements ISmsSenderPort {

    @Value("${twilio.accountSid}")
    private String accountSid;
    @Value("${twilio.authToken}")
    private String authToken;
    @Value("${twilio.fromNumber}")
    private String fromNumber;

    @PostConstruct
    void init() {
        Twilio.init(accountSid, authToken);
    }

    @Override
    public void sendSms(String e164PhoneNumber, String message) {
        Message.creator(
                new com.twilio.type.PhoneNumber(e164PhoneNumber),
                new com.twilio.type.PhoneNumber(fromNumber),
                message
        ).create();
    }
}
