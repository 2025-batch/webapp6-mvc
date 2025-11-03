package com.khadri.mvc.login.service.mapper;

import com.khadri.mvc.login.controller.form.LoginForm;
import com.khadri.mvc.login.service.dto.LoginFormDto;

public class LoginFormDtoMapper {

	public LoginFormDto map(LoginForm form) {
		LoginFormDto formDto = new LoginFormDto();
		formDto.setUser(form.getUserName());
		formDto.setPassword(form.getPassword());
		return formDto;
	}
}
