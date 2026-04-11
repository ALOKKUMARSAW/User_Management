package com.project.user.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.user.management.dto.UsersRequestDto;
import com.project.user.management.dto.UsersResponseDto;
import com.project.user.management.dto.UsersUpdateRequestDto;
import com.project.user.management.entity.Users;
import com.project.user.management.repository.UsersRepository;

@Service
public class UsersServiceImplementation implements UsersService {

    private final UsersRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UsersServiceImplementation(UsersRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

	@Override
	public String register(UsersRequestDto user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UsersResponseDto searchUser(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

    @Override
    public List<UsersResponseDto> viewAllUsers() {
        List<Users> users = repo.findAll();

        return users.stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public UsersResponseDto updateUser(UsersUpdateRequestDto userDto) {

        if (userDto.getId() == null) {
            throw new RuntimeException("User id is required");
        }

        Optional<Users> optionalUser = repo.findById(userDto.getId());

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        Users existingUser = optionalUser.get();

        if (!existingUser.getUsername().equals(userDto.getUsername())
                && repo.existsByUsername(userDto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (!existingUser.getEmail().equals(userDto.getEmail())
                && repo.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (!existingUser.getMobile().equals(userDto.getMobile())
                && repo.existsByMobile(userDto.getMobile())) {
            throw new RuntimeException("Mobile number already exists");
        }

        existingUser.setUsername(userDto.getUsername());
        existingUser.setEmail(userDto.getEmail());
        existingUser.setMobile(userDto.getMobile());
        existingUser.setDob(userDto.getDob());
        existingUser.setGender(userDto.getGender());
        existingUser.setAddress(userDto.getAddress());
        existingUser.setDpUrl(userDto.getDpUrl());

        if (userDto.getPassword() != null && !userDto.getPassword().isBlank()) {
            existingUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }

        Users updatedUser = repo.save(existingUser);

        return mapToResponseDto(updatedUser);
    }

    @Override
    public String deleteUser(Long id) {
        if (!repo.existsById(id)) {
            return "User not found";
        }

        repo.deleteById(id);
        return "User deleted successfully";
    }

    private UsersResponseDto mapToResponseDto(Users user) {
        UsersResponseDto dto = new UsersResponseDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setMobile(user.getMobile());
        dto.setDob(user.getDob());
        dto.setGender(user.getGender());
        dto.setAddress(user.getAddress());
        dto.setDpUrl(user.getDpUrl());
        return dto;
    }

    @Override
    public UsersResponseDto updateUser(Users user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateUser'");
    }
}