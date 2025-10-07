package com.parabank.suites;

import org.testng.TestNG;
import java.util.Arrays;
import java.util.Scanner;

public class TestNGRunner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter browser to run tests (chrome/firefox). Press Enter for default (chrome):");
        String browser = scanner.nextLine().trim();
        if (browser.isEmpty()) browser = "chrome";
        System.setProperty("browser", browser);
        System.out.println("Running ParaBank suite on browser: " + browser);

        TestNG t = new TestNG();
        t.setTestSuites(Arrays.asList("resources/testng.xml"));
        t.run();
        scanner.close();
    }
}
