
package com.credex.backend.dto;

public class DashboardOverviewDTO {

    private double totalAvailable;
    private double totalUsed;
    private double totalAllocated;
    private double utilization;
    private double expiringCredits;

    public DashboardOverviewDTO(
            double totalAvailable,
            double totalUsed,
            double totalAllocated,
            double utilization,
            double expiringCredits) {

        this.totalAvailable = totalAvailable;
        this.totalUsed = totalUsed;
        this.totalAllocated = totalAllocated;
        this.utilization = utilization;
        this.expiringCredits = expiringCredits;
    }

    public double getTotalAvailable() {
        return totalAvailable;
    }

    public double getTotalUsed() {
        return totalUsed;
    }

    public double getTotalAllocated() {
        return totalAllocated;
    }

    public double getUtilization() {
        return utilization;
    }

    public double getExpiringCredits() {
        return expiringCredits;
    }
}
