package com.khadri.mvc.login.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.khadri.mvc.login.connection.DBConnection;
import com.khadri.mvc.login.controller.form.LoginForm;
import com.khadri.mvc.login.controller.mapper.LoginFormMapper;
import com.khadri.mvc.login.service.LoginService;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

	private LoginService service;
	private LoginFormMapper mapper;

	@Override
	public void init() throws ServletException {
		service = new LoginService();
		mapper = new LoginFormMapper();

		ServletContext context = this.getServletContext();
		String un = context.getInitParameter("username");
		String pwd = context.getInitParameter("password");
		String url = context.getInitParameter("url");
		String driver = context.getInitParameter("driver");

		DBConnection.createConnection(driver, url, un, pwd);

	}

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("LoginServlet service(-.-)");
		PrintWriter pw = resp.getWriter();
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		LoginForm loginForm = mapper.map(username, password);
		int count = service.invokeDataValidation(loginForm);

		if (count > 0) {
			pw.println("Login success");
		} else {
			pw.println("Login is invalid");
		}

	}
}
