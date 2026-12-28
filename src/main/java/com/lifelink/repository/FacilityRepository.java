package com.lifelink.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelink.entity.Facility;
import com.lifelink.enums.FacilityType;
import com.lifelink.enums.FacilityVerificationStatus;

@Repository
public interface FacilityRepository extends JpaRepository<Facility, Long> {

	List<Facility> findByFacilityType(FacilityType facilityType);

	List<Facility> findByActiveTrue();

	List<Facility> findByFacilityTypeAndActiveTrue(FacilityType facilityType);

	List<Facility> findByVerificationStatus(FacilityVerificationStatus verificationStatus);

	Optional<Facility> findByRegistrationNumber(String registrationNumber);

	boolean existsByRegistrationNumber(String registrationNumber);

	List<Facility> findByParentFacilityId(Long parentFacilityId);

	List<Facility> findByCityIgnoreCaseAndActiveTrue(String city);

}
