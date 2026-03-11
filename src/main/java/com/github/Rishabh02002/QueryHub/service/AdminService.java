package com.github.Rishabh02002.QueryHub.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.Model.AdminDto;
import com.github.Rishabh02002.QueryHub.Model.AdminResponseDto;
import com.github.Rishabh02002.QueryHub.Model.LoginDto;
import com.github.Rishabh02002.QueryHub.entities.Admin;
import com.github.Rishabh02002.QueryHub.repository.AdminRepository;

import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@Data
@RequiredArgsConstructor
public class AdminService {

    @Autowired
    private final AdminRepository adminRepository;
    @Autowired
    private final ModelMapper modelMapper;

    @Transactional
    public AdminResponseDto saveAdmin(AdminDto adminDto) {
        Admin admin = Admin.builder().name(adminDto.getName()).password(adminDto.getPassword())
                .instituteId(adminDto.getInstituteId()).build();
        return modelMapper.map(adminRepository.save(admin), AdminResponseDto.class);
    }

    public Optional<AdminResponseDto> getAdmin(LoginDto loginDto) {
        Optional<Admin> adminOp = adminRepository.findByInstituteIdAndPassword(loginDto.getInstituteId(), loginDto.getPassword());
        return adminOp.map(admin -> modelMapper.map(admin, AdminResponseDto.class));
    }

}
