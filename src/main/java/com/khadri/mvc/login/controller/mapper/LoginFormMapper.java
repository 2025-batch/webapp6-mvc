package com.khadri.mvc.login.controller.mapper;

import com.khadri.mvc.login.controller.form.LoginForm;

public class LoginFormMapper {

	public LoginForm map(String username, String password) {
		LoginForm form = new LoginForm();
		form.setUserName(username);
		form.setPassword(password);

		return form;
	}
}
