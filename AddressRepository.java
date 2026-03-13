package com.democompanymanagementsystem.repository;

import com.democompanymanagementsystem.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
