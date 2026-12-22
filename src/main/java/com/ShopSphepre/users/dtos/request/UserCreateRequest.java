package com.ShopSphepre.users.dtos.request;
import com.ShopSphepre.users.enums.AuthProvider;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateRequest {

    @Email(message = "Please provide a valid email")
    @Size(max = 150)
    private String email;

    @Pattern(regexp = "^[0-9]{10,15}$",
            message = "Mobile number must contain 10 to 15 digits")
    private String mobileNo;

    @NotBlank(message = "Password is required")
    @Size(min = 5, max = 72, message = "Password must be 5 to 72 characters")
    private String password;

    @NotNull(message = "Auth provider is required")
    private AuthProvider authProvider;

    @AssertTrue(message = "Use EMAIL with an email, or MOBILE with a mobile number")
    public boolean isIdentifierValid() {
        if (authProvider == AuthProvider.EMAIL) return email != null && !email.isBlank();
        if (authProvider == AuthProvider.MOBILE) return mobileNo != null && !mobileNo.isBlank();
        return authProvider == null;
    }
}