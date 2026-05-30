package org.lld.ParkingLot;

public class FourWheelerCostComputation extends CostComputation {
    @Override
    public long price(PricingStrategy PS, ParkingSpot parkingSpot, Ticket ticket) {
        // Always use MinutePricingStrategy
        return new MinutePricingStrategy().price(parkingSpot, ticket);
    }
}

