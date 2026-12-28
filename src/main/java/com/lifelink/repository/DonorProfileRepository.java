package com.lifelink.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelink.entity.DonorProfile;
import com.lifelink.enums.BloodGroup;
import com.lifelink.enums.VerificationStatus;

@Repository
public interface DonorProfileRepository extends JpaRepository<DonorProfile, Long> {

	Optional<DonorProfile> findByUserId(Long userId);

	boolean existsByUserId(Long userId);

	List<DonorProfile> findByBloodGroupAndAvailableTrue(BloodGroup bloodGroup);

	List<DonorProfile> findByBloodGroupAndAvailableTrueAndVerificationStatus(BloodGroup bloodGroup,
			VerificationStatus verificationStatus);
}
