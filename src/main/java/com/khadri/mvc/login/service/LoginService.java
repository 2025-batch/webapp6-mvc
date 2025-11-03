package com.khadri.mvc.login.service;

import com.khadri.mvc.login.controller.form.LoginForm;
import com.khadri.mvc.login.dao.LoginDao;
import com.khadri.mvc.login.service.dto.LoginFormDto;
import com.khadri.mvc.login.service.mapper.LoginFormDtoMapper;

public class LoginService {

	private LoginDao loginDao;
	
	private LoginFormDtoMapper mapper;

	public LoginService() {
		mapper = new LoginFormDtoMapper();
		loginDao = new LoginDao();
	}

	public int invokeDataValidation(LoginForm loginForm) {
		LoginFormDto formDto = mapper.map(loginForm);
		int count = loginDao.checkCredentials(formDto);
		return count;
	}
}
