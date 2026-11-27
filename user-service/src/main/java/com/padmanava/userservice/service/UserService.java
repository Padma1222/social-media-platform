package com.padmanava.userservice.service;

import com.padmanava.userservice.dto.UserRequestDto;
import com.padmanava.userservice.dto.UserResponseDto;
import com.padmanava.userservice.entity.User;
import com.padmanava.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @CacheEvict(value = "users", allEntries = true)
    public UserResponseDto createUser(UserRequestDto requestDto) {
        if (userRepository.existsByUsername(requestDto.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = User.builder()
                .username(requestDto.getUsername())
                .email(requestDto.getEmail())
                .password(passwordEncoder.encode(requestDto.getPassword()))
                .fullName(requestDto.getFullName())
                .bio(requestDto.getBio())
                .roles(new HashSet<>())
                .interests(requestDto.getInterests() != null ? requestDto.getInterests() : new HashSet<>())
                .build();

        user.getRoles().add("ROLE_USER");
        User saved = userRepository.save(user);
        log.info("User created: {}", saved.getUsername());
        return toResponseDto(saved);
    }

    @Cacheable(value = "users", key = "#id")
    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return toResponseDto(user);
    }

    @Cacheable(value = "users", key = "#username")
    @Transactional(readOnly = true)
    public UserResponseDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return toResponseDto(user);
    }

    @CacheEvict(value = "users", allEntries = true)
    public UserResponseDto updateUser(Long id, UserRequestDto requestDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setFullName(requestDto.getFullName());
        user.setBio(requestDto.getBio());
        user.setInterests(requestDto.getInterests());

        User updated = userRepository.save(user);
        return toResponseDto(updated);
    }

    @Transactional(readOnly = true)
    public Page<UserResponseDto> searchUsers(String query, Pageable pageable) {
        return userRepository.searchUsers(query, pageable)
                .map(this::toResponseDto);
    }

    @Transactional(readOnly = true)
    public Page<UserResponseDto> getTrendingUsers(Pageable pageable) {
        return userRepository.findTrendingUsers(pageable)
                .map(this::toResponseDto);
    }

    @CacheEvict(value = "users", allEntries = true)
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setActive(false);
        userRepository.save(user);
        log.info("User deleted: {}", id);
    }

    private UserResponseDto toResponseDto(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .bio(user.getBio())
                .profileImage(user.getProfileImage())
                .coverImage(user.getCoverImage())
                .followersCount(user.getFollowersCount())
                .followingCount(user.getFollowingCount())
                .verified(user.getVerified())
                .active(user.getActive())
                .interests(user.getInterests())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

}
