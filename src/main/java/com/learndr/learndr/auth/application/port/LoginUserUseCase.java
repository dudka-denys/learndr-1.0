package com.learndr.learndr.auth.application.port;

import com.learndr.learndr.auth.application.dto.command.LoginUserCommand;

public interface LoginUserUseCase {
  public void execute(LoginUserCommand cmd);
}
