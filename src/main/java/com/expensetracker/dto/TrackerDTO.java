package com.expensetracker.dto;

import com.expensetracker.enums.TrackType;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author richardnarh
 */
public class TrackerDTO extends BaseDTO{
    private String itemName;
    private TrackType trackType;
    private double amount;
    private LocalDate date;
    private String project;
    private String projectId;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public TrackType getTrackType() {
        return trackType;
    }

    public void setTrackType(TrackType trackType) {
        this.trackType = trackType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }
    
}
