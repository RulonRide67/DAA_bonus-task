package org.example;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        JSONParser parser = new JSONParser();
        JSONArray outputArray = new JSONArray();

        try (FileReader reader = new FileReader("src/main/resources/input.json")) {
            JSONObject obj = (JSONObject) parser.parse(reader);
            JSONArray tests = (JSONArray) obj.get("tests");

            for (Object testObj : tests) {
                JSONObject test = (JSONObject) testObj;
                String name = (String) test.get("name");
                String text = (String) test.get("text");
                String pattern = (String) test.get("pattern");

                // Run KMP algorithm
                KMP kmp = new KMP(text, pattern);
                List<Integer> matches = kmp.search();

                // Collect metrics
                JSONObject result = new JSONObject();
                result.put("testName", name);
                result.put("textLength", text.length());
                result.put("patternLength", pattern.length());
                result.put("matchesCount", matches.size());
                result.put("matchPositions", matches);
                result.put("preprocessingTimeNs", kmp.preprocessingTime);
                result.put("searchTimeNs", kmp.searchTime);
                result.put("totalTimeNs", kmp.preprocessingTime + kmp.searchTime);
                result.put("preprocessingTimeMs", kmp.preprocessingTime / 1_000_000.0);
                result.put("searchTimeMs", kmp.searchTime / 1_000_000.0);
                result.put("totalTimeMs", (kmp.preprocessingTime + kmp.searchTime) / 1_000_000.0);
                result.put("comparisons", kmp.comparisons);
                result.put("lpsArray", arrayToList(kmp.lps));

                outputArray.add(result);
            }

            // Write output to file
            try (FileWriter file = new FileWriter("src/main/resources/output.json")) {
                file.write(prettyPrintJSON(outputArray));
                System.out.println("Results saved to output.json");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Pretty print JSON
    private static String prettyPrintJSON(JSONArray array) {
        return array.toJSONString()
                .replaceAll("\\},\\{", "},\n{")
                .replaceAll("\\[\\{", "[\n  {")
                .replaceAll("\\}\\]", "}\n]")
                .replaceAll(",\"", ",\n    \"")
                .replaceAll(":\\[", ": [")
                .replaceAll("\\],", "],\n   ");
    }

    // Convert int array to list for JSON
    private static JSONArray arrayToList(int[] arr) {
        JSONArray list = new JSONArray();
        if (arr != null) {
            for (int value : arr) {
                list.add(value);
            }
        }
        return list;
    }
}