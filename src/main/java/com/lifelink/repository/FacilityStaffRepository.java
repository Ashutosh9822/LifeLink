package com.lifelink.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelink.entity.FacilityStaff;
import com.lifelink.enums.FacilityStaffRole;
import com.lifelink.enums.StaffStatus;

@Repository
public interface FacilityStaffRepository extends JpaRepository<FacilityStaff, Long> {

	List<FacilityStaff> findByFacilityId(Long facilityId);

	List<FacilityStaff> findByUserId(Long userId);

	List<FacilityStaff> findByFacilityIdAndStatus(Long facilityId, StaffStatus status);

	List<FacilityStaff> findByFacilityIdAndStaffRole(Long facilityId, FacilityStaffRole staffRole);

	Optional<FacilityStaff> findByFacilityIdAndUserId(Long facilityId, Long userId);

	boolean existsByFacilityIdAndUserId(Long facilityId, Long userId);

}
