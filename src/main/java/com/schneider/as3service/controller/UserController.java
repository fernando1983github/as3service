package com.schneider.as3service.controller;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schneider.as3service.model.Setting;
import com.schneider.as3service.model.User;
import com.schneider.as3service.service.SettingService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private SettingService settingService;
	
	private static Logger log = LogManager.getLogger(UserController.class);	
	private List<User> users = new ArrayList<>(List.of(
		new User(1, "Alice"),
		new User(2, "Bob")
	));

	@GetMapping
	public List<User> getAllUsers() {
		Setting setting = settingService.settingByDescription("SERVER_PROD");
        log.trace("Log level: TRACE");
        log.info("Log level: INFO");
        log.debug("Log level: DEBUG");
        log.error("Log level: ERROR");
        log.warn("Log level: WARN");
		log.info("Settings read {}", setting.getValue());
		log.info("retrieving all users");
		return users;
	}
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable int id) {
		log.info("retrieving user with id {}", id);
		for(int i  = 0; i< users.size(); i++) {
			if(users.get(i).id() == id) {
				User foundUser = users.get(i);
				return foundUser;
			}
		}
		return null;
	}
	
	@PostMapping
	public User createUser(@RequestBody User user) {
		log.info("creating user with name {}", user.name());
		User newUser = new User(users.size() + 1, user.name());
		users.add(newUser);
		return newUser;
	}
	
	@PutMapping("/{id}")
	public User updateUser(@PathVariable int id, @RequestBody User updatedUser) {
		log.info("updating user {} with name {}",id, updatedUser.name());
		for(int i  = 0; i< users.size(); i++) {
			if(users.get(i).id() == id) {
				User newUser = new User(id, updatedUser.name());
				users.set(i,  newUser);
				return newUser;
			}
		}
		return null;
	}
	
	@DeleteMapping("/{id}")
	public void deleteUSer(@PathVariable int id) {
		log.info("deleting user with id {}", id);
		users.removeIf(user -> user.id() == id);
	}
}
