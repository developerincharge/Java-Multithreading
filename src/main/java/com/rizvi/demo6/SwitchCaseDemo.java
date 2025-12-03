package com.rizvi.demo6;

public class SwitchCaseDemo {
    public static void main(String[] args) {
        // Test different job roles
        String[] roles = {"Manager", "Developer", "Tester", "Analyst"};

        for (String role : roles) {
            String description = getJobDescription(role);
            int salary = calculateSalary(role);
            System.out.println(role + ": " + description + " | Salary: $" + salary);

        }
    }

    public static String getJobDescription(String jobRole) {
        return switch (jobRole) {
            case "Manager" -> "Leads team and manages projects";
            case "Developer" -> "Develops software applications";
            case "Tester" -> "Ensures software quality";
            case "Analyst" -> "Analyzes requirements and data";
            default -> "General staff role";
        };
    }

    public static int calculateSalary(String jobRole) {
        return switch (jobRole) {
            case "Manager" -> 80000;
            case "Developer" -> 75000;
            case "Tester", "Analyst" -> 60000;
            default -> 50000;
        };
    }
}
