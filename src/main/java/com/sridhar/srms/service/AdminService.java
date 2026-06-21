package com.sridhar.srms.service;

import com.sridhar.srms.dto.LoginRequest;

/**
 * Authentication operations for administrators.
 */
public interface AdminService {

    boolean validateLogin(LoginRequest request);
}
