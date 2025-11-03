package com.khadri.mvc.login.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.khadri.mvc.login.connection.DBConnection;
import com.khadri.mvc.login.service.dto.LoginFormDto;

public class LoginDao {

	public int checkCredentials(LoginFormDto formDto) {
		int count = 0;
		try {

			Connection con = DBConnection.getConnection();
			PreparedStatement stmt = con
					.prepareStatement("select count(*) from schema2025.login where user_name=? AND user_password=?");
			stmt.setString(1, formDto.getUser());
			stmt.setString(2, formDto.getPassword());

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
			}
		} catch (Exception e) {
			System.out.println("Error: " + e);
		}

		return count;

	}
}
