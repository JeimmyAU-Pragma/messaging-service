package com.pragma.notification.domain.spi;

import com.pragma.notification.domain.model.UserContactModel;


import java.util.Optional;

public interface IUserPersistencePort {
    Optional<UserContactModel> findPhoneByUserId(Long userId);

}