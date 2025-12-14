package com.expensetracker.entities;

import com.dolphindoors.resource.jpa.BaseModel;
import com.dolphindoors.resource.jpa.QueryBuilder;
import com.expensetracker.enums.TrackType;
import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 *
 * @author richardnarh
 */
@Entity
@Table(name = "tracker")
public class Tracker extends BaseModel implements Serializable{
    @Column(name = "item_name")
    private String itemName;
    
    @Column(name = "track_type")
    @Enumerated(EnumType.STRING)
    private TrackType trackType;
    
    @Column(name = "amount")
    private double amount;
    
    @Column(name = "date")
    private LocalDate date;
    
    public static final String _project = "project";
    public static final String _projectId = "project.id";
    @JoinColumn(name = "projects", referencedColumnName = "id")
    @ManyToOne
    private Project project;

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
    
    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }
        
    public static QueryBuilder<Tracker> query(EntityManager em) {
        return new QueryBuilder<>(em, Tracker.class);
    }
}
