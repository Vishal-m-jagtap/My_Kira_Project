package com.tp.repository;

import com.tp.model.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address,Integer> {
    List<Address> findAllByUserEmail(String email);

    Address findByUserId(int userId);
    Address findAddressByUserId(int userId);
    Optional<Address> findByIdAndUserId(int addressId, int userId);

}
