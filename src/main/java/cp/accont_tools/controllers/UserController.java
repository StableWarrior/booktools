package cp.accont_tools.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cp.accont_tools.entity.User;
import cp.accont_tools.service.RoleService;
import cp.accont_tools.service.UserServiceImpl;



@Controller
public class UserController {
	/*
	@Autowired
	TaskinfoService taskinfoService;
	@Autowired
	FilistService filistService;
	*/
	@Autowired
	UserServiceImpl userService;
	@Autowired
	RoleService roleService;

	@GetMapping("/")
	public String test() {
		return "index";
	}


	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	@GetMapping("/users")
	public String getUsers(Model m) {
		if(roleService.checkUserRole()) {
		m.addAttribute("users", userService.getAll());
		m.addAttribute("roles", roleService.getAll());
		
		return "users";
		
		} else {
			m.addAttribute("denied", "Доступ отклонен. У Вас недостаточно прав.");
			return "index";
			
		}
	}
	
	@GetMapping("/deluser")
	public String delUser(@RequestParam("userid") Long id){
		System.out.println("deluser id "+id);
		userService.delUser(userService.getById(id));
		return "redirect:/users";
	}
	
	@GetMapping("/edit-user")
	public String saveUsers(@RequestParam("mail") String email, Model m) {
		//System.out.println("edit-user "+email);
		User user = userService.getByEmail(email);
		m.addAttribute("user", user);
		return "registration-adm";
	}
	
	@PostMapping("/save-changed")
	public String saveChanged(@ModelAttribute("user") User user) {	
		userService.saveChanged(user);	
		return "redirect:/users";
	}
	
	@GetMapping("/role")
	public String checkRole() {
		roleService.checkUserRole();
		System.out.println(roleService.checkUserRole());
		return "index";
	}

}
