package com.ecommerce.user.services;


import com.ecommerce.user.dto.AddressDTO;
import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import com.ecommerce.user.models.Address;
import com.ecommerce.user.models.User;
import com.ecommerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	
	public List<UserResponse> fetchAllUsers(){
		return userRepository.findAll().stream()
				.map(this::mapToUserResponse)
				.toList();
	}
	
	public void addUser(UserRequest userRequest){
		User user = new User();
		updateUserFromRequest(user, userRequest);
		userRepository.save(user);
	}
	
	public Optional<UserResponse> getUser(String userId) {
		return userRepository.findById(userId)
				.map(this::mapToUserResponse);
	}
	
	public boolean updateUser(String userId, UserRequest userRequest){
		return userRepository.findById(userId)
				.map(existingUser -> {
					updateUserFromRequest(existingUser, userRequest);
					userRepository.save(existingUser);
					return true;
				}).orElse(false);
	}
	
	private UserResponse mapToUserResponse(User user) {
		
		UserResponse userResponse = new UserResponse();
		userResponse.setId(String.valueOf(user.getId()));
		userResponse.setFirstName(user.getFirstName());
		userResponse.setLastName(user.getLastName());
		userResponse.setEmail(user.getEmail());
		userResponse.setPhone(user.getPhone());
		userResponse.setRole(user.getRole());
		
		if(user.getAddress() != null) {
			AddressDTO addressDTO = new AddressDTO();
			Address address = user.getAddress();
			addressDTO.setStreet(address.getStreet());
			addressDTO.setCity(address.getCity());
			addressDTO.setState(address.getState());
			addressDTO.setCountry(address.getCountry());
			addressDTO.setZipcode(address.getZipcode());
			userResponse.setAddress(addressDTO);
		}
		
		return userResponse;
	}
	
	private void updateUserFromRequest(User user, UserRequest userRequest) {
		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setEmail(userRequest.getEmail());
		user.setPhone(userRequest.getPhone());
		if(userRequest.getAddress() != null) {
			Address address = new Address();
			AddressDTO addressDTO = userRequest.getAddress();
			address.setStreet(addressDTO.getStreet());
			address.setCity(addressDTO.getCity());
			address.setState(addressDTO.getState());
			address.setCountry(addressDTO.getCountry());
			address.setZipcode(addressDTO.getZipcode());
			user.setAddress(address);
		}
	}
	
	

}
