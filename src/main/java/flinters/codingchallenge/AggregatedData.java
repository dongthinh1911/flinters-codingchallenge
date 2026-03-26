package flinters.codingchallenge;

public class AggregatedData {
    private long[] impressions;
    private long[] clicks;
    private double[] spend;
    private long[] conversions;

    public AggregatedData() {
        impressions = new long[50];
        clicks = new long[50];
        spend = new double[50];
        conversions = new long[50];
    }

    public long[] getImpressions() {
        return impressions;
    }

    public long[] getClicks() {
        return clicks;
    }

    public double[] getSpend() {
        return spend;
    }

    public long[] getConversions() {
        return conversions;
    }
}