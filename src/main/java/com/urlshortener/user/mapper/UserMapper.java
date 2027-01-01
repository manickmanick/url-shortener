package com.urlshortener.user.mapper;

import com.urlshortener.user.dto.response.UserResponse;
import com.urlshortener.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getEmailVerifiedAt(),
                user.getCreatedAt()
        );
    }
}