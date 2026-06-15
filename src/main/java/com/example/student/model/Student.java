package com.example.student.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String dept;

    private int mark1;
    private int mark2;
    private int mark3;
    private int mark4;
    private int mark5;

    private int total;
    private double percentage;

    @Transient
    private Integer rank;

    // ======================
    // AUTO CALCULATION
    // ======================
    @PrePersist
    @PreUpdate
    public void calculate() {
        this.total = mark1 + mark2 + mark3 + mark4 + mark5;
        this.percentage = this.total / 5.0;
    }

    // ======================
    // GETTERS & SETTERS
    // ======================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public int getMark1() {
        return mark1;
    }

    public void setMark1(int mark1) {
        this.mark1 = mark1;
    }

    public int getMark2() {
        return mark2;
    }

    public void setMark2(int mark2) {
        this.mark2 = mark2;
    }

    public int getMark3() {
        return mark3;
    }

    public void setMark3(int mark3) {
        this.mark3 = mark3;
    }

    public int getMark4() {
        return mark4;
    }

    public void setMark4(int mark4) {
        this.mark4 = mark4;
    }

    public int getMark5() {
        return mark5;
    }

    public void setMark5(int mark5) {
        this.mark5 = mark5;
    }

    public int getTotal() {
        return total;
    }
    public void setTotal(int total) {
    	this.total = total;
    }

    public double getPercentage() {
        return percentage;
    }
    public void setPercentage(double percentage) {
    	this.percentage = percentage;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }

    // ======================
    // GRADE CALCULATION
    // ======================
    /**
     * Calculate grade based on percentage
     * A: 80-100, B: 60-79, C: 40-59, D: 20-39, F: 0-19
     */
    public String getGrade() {
        if (this.percentage >= 80) {
            return "A";
        } else if (this.percentage >= 60) {
            return "B";
        } else if (this.percentage >= 40) {
            return "C";
        } else if (this.percentage >= 20) {
            return "D";
        } else {
            return "F";
        }
    }
}