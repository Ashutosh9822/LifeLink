
package com.lifelink.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelink.entity.DonationRecord;

@Repository
public interface DonationRecordRepository extends JpaRepository<DonationRecord, Long> {

	List<DonationRecord> findByDonorProfileIdOrderByDonationDateDesc(Long donorProfileId);

	long countByDonorProfileId(Long donorProfileId);
}
