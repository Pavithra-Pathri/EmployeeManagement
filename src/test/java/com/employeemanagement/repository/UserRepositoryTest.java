/*
 * Created by Pavithra
 */

package com.employeemanagement.repository;

import com.employeemanagement.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .username("testuser")
                .email("test@example.com")
                .password("encodedPassword")
                .role(User.Role.ROLE_USER)
                .build();

        userRepository.save(user);
    }

    @Test
    void findByUsername_WhenExists_ShouldReturnUser() {
        Optional<User> found = userRepository.findByUsername("testuser");

        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("test@example.com");
        assertThat(found.get().getRole()).isEqualTo(User.Role.ROLE_USER);
    }

    @Test
    void findByUsername_WhenNotExists_ShouldReturnEmpty() {
        Optional<User> found = userRepository.findByUsername("unknown");

        assertThat(found).isEmpty();
    }

    @Test
    void findByEmail_WhenExists_ShouldReturnUser() {
        Optional<User> found = userRepository.findByEmail("test@example.com");

        assertThat(found).isPresent();
        assertThat(found.get().getUsername()).isEqualTo("testuser");
    }

    @Test
    void existsByUsername_WhenExists_ShouldReturnTrue() {
        assertThat(userRepository.existsByUsername("testuser")).isTrue();
    }

    @Test
    void existsByUsername_WhenNotExists_ShouldReturnFalse() {
        assertThat(userRepository.existsByUsername("unknown")).isFalse();
    }

    @Test
    void existsByEmail_WhenExists_ShouldReturnTrue() {
        assertThat(userRepository.existsByEmail("test@example.com")).isTrue();
    }

    @Test
    void existsByEmail_WhenNotExists_ShouldReturnFalse() {
        assertThat(userRepository.existsByEmail("other@example.com")).isFalse();
    }

    @Test
    void save_ShouldPersistUser() {
        User newUser = User.builder()
                .username("adminuser")
                .email("admin@example.com")
                .password("encodedPassword")
                .role(User.Role.ROLE_ADMIN)
                .build();

        User saved = userRepository.save(newUser);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getRole()).isEqualTo(User.Role.ROLE_ADMIN);
    }
}
