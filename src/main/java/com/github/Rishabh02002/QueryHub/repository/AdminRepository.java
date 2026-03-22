package com.github.Rishabh02002.QueryHub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.github.Rishabh02002.QueryHub.entities.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long>{

    public Optional<Admin> findByInstituteIdAndPassword(String instituteId, String password);
    Optional<Admin> findByInstituteId(String instituteId);
}
