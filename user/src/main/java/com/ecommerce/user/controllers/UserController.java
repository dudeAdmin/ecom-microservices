package com.ecommerce.user.controllers;

import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import com.ecommerce.user.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
	
	
	private final UserService userService;
	
	@GetMapping
	public ResponseEntity<List<UserResponse>> getAllUser(){
		return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){
		userService.addUser(userRequest);
		return new ResponseEntity<>("User added successfully.", HttpStatus.CREATED);
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<UserResponse> getUser(@PathVariable String userId) {
		return userService.getUser(userId).map(ResponseEntity::ok).
				orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PutMapping("/{userId}")
	public ResponseEntity<String> updateUser(@PathVariable String userId, @RequestBody UserRequest userRequest){
		boolean updated = userService.updateUser(userId, userRequest);
		if(updated) {
			return new ResponseEntity<>("User updated successfully.", HttpStatus.OK);
		}else {
			return ResponseEntity.notFound().build();
		}
	}

}
