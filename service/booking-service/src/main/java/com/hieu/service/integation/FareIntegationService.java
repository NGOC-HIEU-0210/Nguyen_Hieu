package com.hieu.service.integation;

import org.springframework.stereotype.Service;

import com.hieu.client.PricingClient;
import com.hieu.payload.response.FareResponse;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FareIntegationService {
    private final PricingClient pricingClient;

    public Double calculateFareTotal(Long fareId) {
        FareResponse fare = pricingClient.getFareById(fareId);
        Double baseFare = fare.getBaseFare();
        Double taxesAndFees = fare.getTaxesAndFees() != null ? fare.getTaxesAndFees() : 0.0;
        Double airlineFees = fare.getAirlineFees() != null ? fare.getAirlineFees() : 0.0;
        return baseFare + taxesAndFees + airlineFees;

    }
}
