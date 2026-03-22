package com.github.Rishabh02002.QueryHub.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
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

    private final AdminRepository adminRepository;
    private final ModelMapper modelMapper;

   
    @Transactional
    public AdminResponseDto saveAdmin(AdminDto adminDto) {
     
        Admin admin = Admin.builder()
                .name(adminDto.getName())
                .instituteId(adminDto.getInstituteId())
                .password(adminDto.getPassword()) 
                .build();

        Admin savedAdmin = adminRepository.save(admin);

        
        return modelMapper.map(savedAdmin, AdminResponseDto.class);
    }

    
    public Optional<AdminResponseDto> login(LoginDto loginDto) {
        return adminRepository.findByInstituteIdAndPassword(
                loginDto.getInstituteId(),
                loginDto.getPassword()).map(admin -> modelMapper.map(admin, AdminResponseDto.class));
    }

    
    public AdminResponseDto getAdminById(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with ID: " + id));
        return modelMapper.map(admin, AdminResponseDto.class);
    }

}
