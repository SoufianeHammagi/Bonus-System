package com.bonussystem.model;

public class Employee {

    private final String name;
    private final int yearsOfService;
    private final int performanceScore;
    private final int completedProjects;
    private final int absenceDays;
    private final boolean isTeamLeader;

    public Employee(String name, int yearsOfService, int performanceScore,
                    int completedProjects, int absenceDays, boolean isTeamLeader) {
        this.name = name;
        this.yearsOfService = yearsOfService;
        this.performanceScore = performanceScore;
        this.completedProjects = completedProjects;
        this.absenceDays = absenceDays;
        this.isTeamLeader = isTeamLeader;
    }

    public String getName() {
        return name;
    }

    public int getYearsOfService() {
        return yearsOfService;
    }

    public int getPerformanceScore() {
        return performanceScore;
    }

    public int getCompletedProjects() {
        return completedProjects;
    }

    public int getAbsenceDays() {
        return absenceDays;
    }

    public boolean isTeamLeader() {
        return isTeamLeader;
    }
}
