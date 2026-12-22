package com.ShopSphepre.users.dtos.response;
import com.ShopSphepre.users.enums.AuthProvider;
import com.ShopSphepre.users.enums.Role;
import com.ShopSphepre.users.enums.UserStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;


@Getter
@Setter
@Builder
public class UserResponse {

    private Long id;

    private String email;

    private String mobileNo;

    private AuthProvider authProvider;

    private UserStatus userStatus;

    private Role role;

    private Boolean emailVerified;

    private Boolean phoneVerified;

    private Instant createdAt;

    private Instant updatedAt;
}