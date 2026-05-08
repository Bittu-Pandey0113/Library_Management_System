package com.ty.lms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ty.lms.model.User;
import com.ty.lms.util.DBConnection;

public class UserDAO {

	public boolean register(User user) {

		String sql ="insert into users(name,email,contact,gender,role,password) values(?,?,?,?,?,?)";

		try (
				Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getContact());
			ps.setString(4, user.getGender());
			ps.setString(5, user.getRole());
			ps.setString(6, user.getPassword());
			ps.executeUpdate();

			return true;
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public User login(String email, String password) {
		String sql ="select * from users where email=? and password=?";

		try (
				Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				User u = new User();
				u.setId(rs.getInt("id"));
				u.setRole(rs.getString("role"));
				return u;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}