package com.fatmatrukyilmaz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatmatrukyilmaz.entities.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

}
