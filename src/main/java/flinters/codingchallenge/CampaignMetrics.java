package flinters.codingchallenge;

public class CampaignMetrics {
    private String campaignId;
    private long totalImpressions;
    private long totalClicks;
    private double totalSpend;
    private long totalConversions;
    private Double ctr;
    private Double cpa;

    public CampaignMetrics(String campaignId, long totalImpressions, long totalClicks,
                           double totalSpend, long totalConversions) {
        this.campaignId = campaignId;
        this.totalImpressions = totalImpressions;
        this.totalClicks = totalClicks;
        this.totalSpend = totalSpend;
        this.totalConversions = totalConversions;

        this.ctr = (totalImpressions == 0) ? null : (double) totalClicks / totalImpressions;
        this.cpa = (totalConversions == 0) ? null : totalSpend / totalConversions;
    }

    public String getCampaignId() {
        return campaignId;
    }

    public long getTotalImpressions() {
        return totalImpressions;
    }

    public long getTotalClicks() {
        return totalClicks;
    }

    public double getTotalSpend() {
        return totalSpend;
    }

    public long getTotalConversions() {
        return totalConversions;
    }

    public Double getCtr() {
        return ctr;
    }

    public Double getCpa() {
        return cpa;
    }
}