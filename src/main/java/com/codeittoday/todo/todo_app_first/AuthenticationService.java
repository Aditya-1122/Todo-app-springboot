package com.codeittoday.todo.todo_app_first;

import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

	
	public boolean authenticate(String username, String password) {
		boolean isValidUserName = username.equalsIgnoreCase("Aditya");
		boolean isValidPassword = password.equalsIgnoreCase("Aditya#123");
		
		return isValidUserName && isValidPassword;
	}
}
