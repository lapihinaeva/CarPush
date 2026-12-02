package org.example.partner.repository;

import org.example.partner.entity.Partner;
import org.example.partner.entity.PartnerCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartnerRepository extends JpaRepository<Partner, Long> {
    List<Partner> findByCategory(PartnerCategory category);
}