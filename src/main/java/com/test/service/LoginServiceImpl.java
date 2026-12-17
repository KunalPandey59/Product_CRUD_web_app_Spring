package com.test.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.dao.LoginDao;
import com.test.model.User;

@Service
public class LoginServiceImpl implements LoginService{
	
	@Autowired
	private LoginDao ldao;

	@Override
	public User validateUser(String uname, String passwd) {
		
		return ldao.auntheticateUser(uname,passwd);
	}

}
