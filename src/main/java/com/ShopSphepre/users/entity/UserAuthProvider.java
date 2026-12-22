package com.ShopSphepre.users.entity;

import com.ShopSphepre.common.entity.BaseEntity;
import com.ShopSphepre.users.enums.AuthProvider;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "user_auth_providers", uniqueConstraints = {
        @UniqueConstraint(name = "uk_provider_identity",
                columnNames = {"provider", "provider_id"}),
        @UniqueConstraint(name = "uk_user_provider",
                columnNames = {"user_id", "provider"})
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAuthProvider extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private AuthProvider provider;

    @Column(name = "provider_id", nullable = false)
    private String providerId;

    @Column(name = "provider_email", length = 150)
    private String providerEmail;
}