package com.codeittoday.todo.todo_app_first;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("name")
public class LoginController {

	private AuthenticationService authenticationService;
	
	
	public LoginController(AuthenticationService authenticationService) {
		super();
		this.authenticationService = authenticationService;
	}

	@RequestMapping(value="login",method = RequestMethod.GET)
	public String goToLoginPage() {
		
		return "login";
	}
	
	@RequestMapping(value="login",method = RequestMethod.POST)
	public String goToWelcomePage(@RequestParam String name, String pass, ModelMap model) {
		model.put("name",name);
		
		//Authentication
        if(authenticationService.authenticate(name,pass)) {
               return "welcome";   	
        }
        model.put("errorMessage", "Invalid Credentials");
		return "login";
	}
	
}
