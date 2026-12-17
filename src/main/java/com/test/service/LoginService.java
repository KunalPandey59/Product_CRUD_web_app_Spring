package com.test.service;

import com.test.model.User;

public interface LoginService {

	User validateUser(String uname, String passwd);

}
