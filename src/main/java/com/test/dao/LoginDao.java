package com.test.dao;

import com.test.model.User;

public interface LoginDao {

	User auntheticateUser(String uname, String passwd);

}
