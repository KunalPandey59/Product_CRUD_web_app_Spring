package com.test.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.model.User;

@Repository
public class LoginDaoImpl implements LoginDao {

	@Autowired
	private JdbcTemplate jdbctemplate;

	@Override
	public User auntheticateUser(String uname, String passwd) {

		String sql = "SELECT * FROM MYUSER WHERE USERNAME = ? AND PASSWORD = ?";
		try {
			return jdbctemplate.queryForObject(sql, (rs, rowNum) -> {
				User user = new User();
				user.setUname(rs.getString("username"));

				user.setRole(rs.getString("role"));
				return user;
				
			}, uname, passwd);
		} catch (EmptyResultDataAccessException e) {
			e.printStackTrace();
			return null; // No matching user
		}
	}
}
