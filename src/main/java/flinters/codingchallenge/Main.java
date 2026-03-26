package flinters.codingchallenge;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final int MAX_CAMPAIGNS = 50;

    public static void main(String[] args) throws Exception {

        File inputFile = new File("ad_data.csv");

        if (!inputFile.exists()) {
            System.err.println("File not found: " + inputFile.getAbsolutePath());
            return;
        }

        AggregatedData aggregatedData = aggregateFromCsv(inputFile);

        List<CampaignMetrics> campaignMetricsList = buildCampaignMetrics(aggregatedData);
        List<CampaignMetrics> topCtrCampaigns = getTop10HighestCtr(campaignMetricsList);
        List<CampaignMetrics> topCpaCampaigns = getTop10LowestCpa(campaignMetricsList);

        writeCsv("top10_ctr.csv", topCtrCampaigns);
        writeCsv("top10_cpa.csv", topCpaCampaigns);
    }

    private static AggregatedData aggregateFromCsv(File file) {

        AggregatedData data = new AggregatedData();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file),
                StandardCharsets.UTF_8),4 * 1024 * 1024)) {

            String line;
            boolean isHeader = true;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                parseAndAggregateLine(line, lineNumber, data);
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + file.getName());
        }

        return data;
    }

    private static void parseAndAggregateLine(String line, int lineNumber, AggregatedData data) {
        try {
            int comma1 = line.indexOf(',');
            int comma2 = line.indexOf(',', comma1 + 1);
            int comma3 = line.indexOf(',', comma2 + 1);
            int comma4 = line.indexOf(',', comma3 + 1);
            int comma5 = line.indexOf(',', comma4 + 1);

            if (comma5 == -1) throw new RuntimeException("invalid line: " + line);

            String campaignId = line.substring(0, comma1);
            if (!campaignId.startsWith("CMP"))
                throw new RuntimeException("invalid campaign");

            int campaignNumber = Integer.parseInt(campaignId.substring(3));

            int idx = campaignNumber - 1;

            long impressions = Long.parseLong(line.substring(comma2 + 1, comma3));
            long clicks = Long.parseLong(line.substring(comma3 + 1, comma4));
            double spend = Double.parseDouble(line.substring(comma4 + 1, comma5));
            long conversions = Long.parseLong(line.substring(comma5 + 1));

            data.getImpressions()[idx] += impressions;
            data.getClicks()[idx] += clicks;
            data.getSpend()[idx] += spend;
            data.getConversions()[idx] += conversions;

        } catch (Exception e) {
            System.err.println("skip invalid row at line " + lineNumber + "with value " + line);
        }
    }

    private static List<CampaignMetrics> buildCampaignMetrics(AggregatedData data) {

        List<CampaignMetrics> list = new ArrayList<>();

        for (int i = 0; i < MAX_CAMPAIGNS; i++) {
            list.add(new CampaignMetrics(
                    "CMP" + String.format("%03d", i + 1),
                    data.getImpressions()[i],
                    data.getClicks()[i],
                    data.getSpend()[i],
                    data.getConversions()[i]
            ));
        }

        return list;
    }

    private static List<CampaignMetrics> getTop10HighestCtr(List<CampaignMetrics> list) {
        return list.stream()
                .sorted((a, b) -> Double.compare(b.getCtr(), a.getCtr()))
                .limit(10)
                .collect(Collectors.toList());
    }

    private static List<CampaignMetrics> getTop10LowestCpa(List<CampaignMetrics> list) {
        return list.stream()
                .filter(c -> c.getTotalConversions() > 0)
                .sorted(Comparator.comparingDouble(CampaignMetrics::getCpa))
                .limit(10)
                .collect(Collectors.toList());
    }

    private static void writeCsv(String fileName, List<CampaignMetrics> campaignMetricsList) throws Exception {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("campaign_id,total_impressions,total_clicks,total_spend,total_conversions,CTR,CPA");
            writer.newLine();

            for (CampaignMetrics metrics : campaignMetricsList) {

                writer.write(
                        metrics.getCampaignId() + "," +
                                metrics.getTotalImpressions() + "," +
                                metrics.getTotalClicks() + "," +
                                String.format("%.2f", metrics.getTotalSpend()) + "," +
                                metrics.getTotalConversions() + "," +
                                String.format("%.4f", metrics.getCtr()) + "," +
                                (metrics.getCpa() == null ? "" : String.format("%.2f", metrics.getCpa()))
                );

                writer.newLine();
            }
        }
    }
}