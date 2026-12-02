package org.example.partner.service;

import org.example.partner.entity.Partner;
import org.example.partner.entity.PartnerCategory;
import org.example.partner.repository.PartnerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartnerService {

    private final PartnerRepository partnerRepository;

    public PartnerService(PartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    public List<Partner> getAll() {
        return partnerRepository.findAll();
    }

    public List<Partner> getByCategory(String category) {
        if (category == null || category.isBlank()) {
            return partnerRepository.findAll();
        }
        return partnerRepository.findByCategory(PartnerCategory.valueOf(category));
    }

    public Partner save(Partner partner) {
        return partnerRepository.save(partner);
    }
}