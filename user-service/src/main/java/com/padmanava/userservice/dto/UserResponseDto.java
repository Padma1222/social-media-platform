package com.padmanava.userservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private Long id;

    private String username;

    private String email;

    private String fullName;

    private String bio;

    private String profileImage;

    private String coverImage;

    private Long followersCount;

    private Long followingCount;

    private Boolean verified;

    private Boolean active;

    private Set<String> interests;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
