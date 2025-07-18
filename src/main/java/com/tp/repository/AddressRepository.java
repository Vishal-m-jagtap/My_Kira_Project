package com.tp.repository;

import com.tp.model.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Integer> {

    Optional<Address> findByIdAndUserId(int addressId, int userId);

}
