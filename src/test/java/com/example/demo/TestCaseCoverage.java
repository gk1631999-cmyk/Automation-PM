package com.example.demo;

import java.util.HashSet;
import java.util.Set;

public class TestCaseCoverage {

    private static Set<String> coveredTestCases = new HashSet<>();

    // ✅ Correct method (no inner class)
    public static void markCovered(String testCaseId, String description) {
        coveredTestCases.add(testCaseId);
        System.out.println(testCaseId + " - " + description + " executed");
    }

    public static void printSummary() {
        System.out.println("TEST CASE COVERAGE SUMMARY");
        for (String tc : coveredTestCases) {
            System.out.println(tc);
        }
        System.out.println("Total Covered Test Cases: " + coveredTestCases.size());
        System.out.println("TestReport");
    }
}