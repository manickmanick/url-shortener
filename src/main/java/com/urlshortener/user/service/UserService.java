package com.urlshortener.user.service;

import com.urlshortener.user.entity.User;
import com.urlshortener.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User createVerifiedUser(
            String firstName,
            String lastName,
            String email,
            String passwordHash,
            String phoneNumber
    ) {

        String normalizedEmail =
                email.trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalStateException(
                    "Unable to complete registration."
            );
        }

        User user = new User();

        user.setFirstName(firstName.trim());
        user.setLastName(lastName.trim());
        user.setEmail(normalizedEmail);
        user.setPasswordHash(passwordHash);
        user.setPhoneNumber(phoneNumber);
        user.setEmailVerifiedAt(
                java.time.Instant.now()
        );

        return userRepository.save(user);
    }
}