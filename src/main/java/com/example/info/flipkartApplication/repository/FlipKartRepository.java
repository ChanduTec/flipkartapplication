package com.example.info.flipkartApplication.repository;

import com.example.info.flipkartApplication.entity.FlipKart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlipKartRepository extends JpaRepository<FlipKart, Integer> {

    FlipKart findByFlipKartProductAddress(String address);

    FlipKart findByFlipKartProductName(String address);
}
