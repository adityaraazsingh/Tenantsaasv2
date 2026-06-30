package com.multitenancySaas.Tenantsaas.repo;

import com.multitenancySaas.Tenantsaas.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity , Long> {
}
