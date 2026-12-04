package com.learndr.learndr.auth.application.service;

import com.learndr.learndr.auth.application.dto.command.LoginUserCommand;
import com.learndr.learndr.auth.application.port.LoginUserUseCase;
import com.learndr.learndr.auth.domain.repository.UserRepository;

public class LoginUserService implements LoginUserUseCase {
  UserRepository repository;

  public LoginUserService(UserRepository repository) {

    this.repository = repository;
  }

  @Override
  public void execute(LoginUserCommand cmd) {

  }
}
