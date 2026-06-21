package com.sridhar.srms.service;

import com.sridhar.srms.dto.LoginRequest;
import com.sridhar.srms.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;

    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public boolean validateLogin(LoginRequest request) {
        return adminRepository
                .findByUsernameAndPassword(request.getUsername(), request.getPassword())
                .isPresent();
    }
}
