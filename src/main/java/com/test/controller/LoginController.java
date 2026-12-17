package com.test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.test.model.User;
import com.test.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class LoginController {

	@Autowired
	private LoginService service;

	@GetMapping({ "", "/" })
	public String displayForm() {
		return "login";
	}

	@PostMapping("/validate")
	public ModelAndView validateUser(@RequestParam("uname") String uname, @RequestParam("passwd") String passwd,
			HttpSession session) {

		System.out.println("UserName " + uname + "pass" + passwd);
		User u = service.validateUser(uname, passwd);

		if (u != null) {
			session.setAttribute("user", u);
			System.out.println("Aurthorize User");
			return new ModelAndView("redirect:/product/viewproduct");
		} else {
			System.out.println("Wrong Crendential");
			return new ModelAndView("login", "message", "Wrong credentials pls reenter");
		}
//		return null;
	}
}
