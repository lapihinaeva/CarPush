package org.example.config;

import org.example.partner.entity.Partner;
import org.example.partner.entity.PartnerCategory;
import org.example.partner.repository.PartnerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initPartners(PartnerRepository partnerRepository) {
        return args -> {
            if (partnerRepository.count() == 0) {
                Partner p1 = new Partner();
                p1.setName("Лукойл");
                p1.setAddress("Москва, Тверская улица");
                p1.setLat(55.7601);
                p1.setLng(37.6187);
                p1.setCategory(PartnerCategory.GAS_STATION);

                Partner p2 = new Partner();
                p2.setName("Мойка 24");
                p2.setAddress("Москва, Арбат");
                p2.setLat(55.7522);
                p2.setLng(37.5925);
                p2.setCategory(PartnerCategory.CAR_WASH);

                Partner p3 = new Partner();
                p3.setName("СТО АвтоСервис");
                p3.setAddress("Москва, Ленинский проспект");
                p3.setLat(55.7048);
                p3.setLng(37.5861);
                p3.setCategory(PartnerCategory.SERVICE_STATION);

                Partner p4 = new Partner();
                p4.setName("Городская парковка");
                p4.setAddress("Москва, Охотный ряд");
                p4.setLat(55.7579);
                p4.setLng(37.6156);
                p4.setCategory(PartnerCategory.PARKING);

                Partner p5 = new Partner();
                p5.setName("Электрозарядка CityCharge");
                p5.setAddress("Москва, Пресненская набережная");
                p5.setLat(55.7496);
                p5.setLng(37.5371);
                p5.setCategory(PartnerCategory.CHARGING);

                partnerRepository.save(p1);
                partnerRepository.save(p2);
                partnerRepository.save(p3);
                partnerRepository.save(p4);
                partnerRepository.save(p5);
            }
        };
    }
}