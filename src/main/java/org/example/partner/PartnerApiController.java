package org.example.partner.controller;

import org.example.partner.entity.Partner;
import org.example.partner.service.PartnerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
public class PartnerApiController {

    private final PartnerService partnerService;

    public PartnerApiController(PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    @GetMapping
    public List<Partner> getPartners(@RequestParam(required = false) String category) {
        return partnerService.getByCategory(category);
    }
}