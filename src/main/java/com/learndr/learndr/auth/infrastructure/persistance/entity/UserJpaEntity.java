package com.learndr.learndr.auth.infrastructure.persistance.entity;

import java.time.Instant;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "\"idUser\"", nullable = false)
  private Long idUser;

  @Column(name = "\"userName\"", nullable = false)
  private String userName;

  @Column(name = "email", nullable = false)
  private String email;

  @Column(name = "\"preferredLocale\"", nullable = false)
  private String preferredLocale;

  @Column(name = "\"fkRoleId\"", nullable = false)
  private int fkRoleId = 1;

  @Column(name = "\"passwordHash\"", nullable = false)
  private String passwordHash;

  @Column(name = "\"emailVerifiedAt\"")
  private Instant emailVerifiedAt;

  @Column(name = "\"lastLoginAt\"")
  private Instant lastLoginAt;

  protected UserJpaEntity() {
  }

  public UserJpaEntity(
      String userName,
      String email,
      String preferredLocale,
      String passwordHash) {
    this.userName = userName;
    this.email = email;
    this.preferredLocale = preferredLocale;
    this.passwordHash = passwordHash;
  }

  public UserJpaEntity(
      String userName,
      String email,
      String preferredLocale,
      String passwordHash,
      int fkRoleId) {
    this(userName, email, preferredLocale, passwordHash);
    this.fkRoleId = fkRoleId;
  }

  public Long getIdUser() {
    return idUser;
  }

  public String getUserName() {
    return userName;
  }

  public String getEmail() {
    return email;
  }

  public String getPreferredLocale() {
    return preferredLocale;
  }

  public int getFkRoleId() {
    return fkRoleId;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public Instant getEmailVerifiedAt() {
    return emailVerifiedAt;
  }

  public Instant getLastLoginAt() {
    return lastLoginAt;
  }
}
