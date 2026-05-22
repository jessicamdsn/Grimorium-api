package com.Grimorium.grimorium_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Grimorium.grimorium_api.entity.Department;
import com.Grimorium.grimorium_api.entity.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {
    
}
