package com.rizvi.demo6;

public class SwitchDaysOfWeekDemo {
    public static void main(String[] args) {
        // Test the switch with different inputs
        System.out.println("MON: " + getDayOfWeek("MON"));
        System.out.println("Fri: " + getDayOfWeek("Fri"));
        System.out.println("Sun: " + getDayOfWeek("Sun"));
        System.out.println("ABC: " + getDayOfWeek("ABC"));
    }

    public static String getDayOfWeek(String day) {
        return switch (day) {
            case "MON" -> "Monday";
            case "Tues" -> "Tuesday";
            case "Wed" -> "Wednesday";
            case "Thur" -> "Thursday";
            case "Fri" -> "Friday";
            case "Sat", "Sun" -> "Weekend";
            default -> "Invalid day";
        };
    }
}