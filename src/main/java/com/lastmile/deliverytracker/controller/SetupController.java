package com.lastmile.deliverytracker.controller;

import com.lastmile.deliverytracker.entity.CodRate;
import com.lastmile.deliverytracker.entity.RateCard;
import com.lastmile.deliverytracker.entity.Zone;
import com.lastmile.deliverytracker.enums.OrderType;
import com.lastmile.deliverytracker.repository.CodRateRepository;
import com.lastmile.deliverytracker.repository.RateCardRepository;
import com.lastmile.deliverytracker.repository.ZoneRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/setup")
public class SetupController {

    private final ZoneRepository zoneRepository;
    private final RateCardRepository rateCardRepository;
    private final CodRateRepository codRateRepository;

    public SetupController(
            ZoneRepository zoneRepository,
            RateCardRepository rateCardRepository,
            CodRateRepository codRateRepository
    ) {
        this.zoneRepository = zoneRepository;
        this.rateCardRepository = rateCardRepository;
        this.codRateRepository = codRateRepository;
    }

    @PostMapping("/zone")
    public Zone createZone(@RequestParam String name) {

        Zone zone = new Zone(name);

        return zoneRepository.save(zone);
    }

    @PostMapping("/rate")
    public RateCard createRate(
            @RequestParam Long pickupZoneId,
            @RequestParam Long dropZoneId,
            @RequestParam OrderType orderType,
            @RequestParam Double ratePerKg
    ) {

        Zone pickupZone = zoneRepository
                .findById(pickupZoneId)
                .orElseThrow(() ->
                        new RuntimeException("Pickup zone not found"));

        Zone dropZone = zoneRepository
                .findById(dropZoneId)
                .orElseThrow(() ->
                        new RuntimeException("Drop zone not found"));

        RateCard rateCard = new RateCard(
                pickupZone,
                dropZone,
                orderType,
                ratePerKg
        );

        return rateCardRepository.save(rateCard);
    }

    @PostMapping("/cod-rate")
    public CodRate createCodRate(
            @RequestParam OrderType orderType,
            @RequestParam Double surcharge
    ) {

        CodRate codRate = new CodRate(
                orderType,
                surcharge
        );

        return codRateRepository.save(codRate);
    }
}