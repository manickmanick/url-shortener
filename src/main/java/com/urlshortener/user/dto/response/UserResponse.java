package com.urlshortener.user.dto.response;

import java.time.Instant;

public record UserResponse(

        Long id,

        String firstName,

        String lastName,

        String email,

        String phoneNumber,

        Instant emailVerifiedAt,

        Instant createdAt

) {
}