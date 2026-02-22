package com.ecommercehub.service.impl;

import com.ecommercehub.dto.UserProfileDTO;
import com.ecommercehub.entity.User;
import com.ecommercehub.repository.UserRepository;
import com.ecommercehub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserProfileDTO getCurrentUserProfile() {
        User user = getCurrentUser();
        return mapToDTO(user);
    }

    @Override
    public UserProfileDTO updateUserProfile(UserProfileDTO profileDTO) {
        User user = getCurrentUser();
        user.setName(profileDTO.getName());
        // Email update might require more complex logic (re-verification, etc.), 
        // for now keeping it simple.
        user.setEmail(profileDTO.getEmail());
        User updatedUser = userRepository.save(user);
        return mapToDTO(updatedUser);
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private UserProfileDTO mapToDTO(User user) {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
