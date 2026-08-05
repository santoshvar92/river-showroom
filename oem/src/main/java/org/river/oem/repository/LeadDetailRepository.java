package org.river.oem.repository;

import org.river.oem.entity.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeadDetailRepository extends JpaRepository<Lead, Long> {

}