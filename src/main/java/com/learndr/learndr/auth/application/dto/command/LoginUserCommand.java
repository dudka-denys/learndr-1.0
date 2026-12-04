package com.learndr.learndr.auth.application.dto.command;

public record LoginUserCommand(
    String email,
    String password) {
}
