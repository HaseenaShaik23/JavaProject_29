
package com.cg.SpringMVCProject29_2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;



@Controller
public class HomeController {
	@RequestMapping("/")
	public String home(Model model)
	{
		model.addAttribute("msg", "Hello from SpringMvc");
		return "home";
	}

}
