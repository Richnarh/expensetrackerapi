package com.expensetracker.dto;

import java.time.LocalDate;

/**
 *
 * @author richardnarh
 */
public class ProjectDTO extends BaseDTO{
    private String projectName;
    private double capitalInvestment;
    private LocalDate startDate;
    private LocalDate endDate;

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public double getCapitalInvestment() {
        return capitalInvestment;
    }

    public void setCapitalInvestment(double capitalInvestment) {
        this.capitalInvestment = capitalInvestment;
    }
    
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    
}
