package com.pranshukk.controller;

import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;


//import com.pranshukk.model.Player;

@Controller
public class HelloController {
	
	@RequestMapping("/appstore")
	//@ResponseBody
	public String hello() {
		return "apple";		// returning a view...
	}
//	
//	@RequestMapping("/mi")
//	public String mumbaiIndians() {
//		return "rohit";		// returning a view...
//	}

//	@RequestMapping("/playerName")
//	public String displayPlayer(Model model) {
//		Player player = new Player();
//		player.setJno(45);
//		player.setMp(100);
//		player.setPlayerName("Rohit");
//		player.setRs(50000);
//		model.addAttribute("myplayer", player);		//model.addAttribute("Name to access in frontEnd", what object we are sending)
//		
//		return "ipl";		// returning a view...
//	}
}
