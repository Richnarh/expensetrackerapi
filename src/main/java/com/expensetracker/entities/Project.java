package com.expensetracker.entities;

import com.dolphindoors.resource.jpa.BaseModel;
import com.dolphindoors.resource.jpa.QueryBuilder;
import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.Table;

/**
 *
 * @author richardnarh
 */
@Entity
@Table(name = "projects")
public class Project extends BaseModel implements Serializable{
    public static final String _projectName = "projectName";
    @Column(name = "project_name", unique = true)
    private String projectName;
    
    @Column(name = "capital_investment")
    private double capitalInvestment;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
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
    
    public static QueryBuilder<Project> query(EntityManager em) {
        return new QueryBuilder<>(em, Project.class);
    }
}

