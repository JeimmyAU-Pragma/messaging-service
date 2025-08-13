package com.pragma.notification.infrastructure.out.feignClient.Adapter;

import com.pragma.notification.application.dto.external.UserResponseDto;
import com.pragma.notification.infrastructure.out.feignClient.IUserFeignPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserFeignAdapter implements IUserFeignPort {
    private final IUserFeignPort userClient;

    @Override
    public UserResponseDto getUserById(Long id) {
        return userClient.getUserById(id);
    }

    @Override
    public UserResponseDto getUserAuthenticated() {
        return userClient.getUserAuthenticated();
    }
/*
    @Override
    public Optional<String> findPhoneByUserId(Long userId) {
        try {
            String phone = client.getPhoneByUserId(userId);
            return Optional.ofNullable(phone);
        } catch (Exception ex) {
            return Optional.empty();
        }
    }*/
}
