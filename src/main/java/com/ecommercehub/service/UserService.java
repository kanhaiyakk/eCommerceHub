package com.ecommercehub.service;

import com.ecommercehub.dto.UserProfileDTO;

public interface UserService {
    UserProfileDTO getCurrentUserProfile();
    UserProfileDTO updateUserProfile(UserProfileDTO profileDTO);
}
