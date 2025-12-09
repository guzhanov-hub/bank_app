package ru.learn.bank_app.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "operations")
public class Operation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "oper_date")
    private Date operDate;
    @Column(name = "summa")
    private Integer summa;
    @Column(name = "oper_type")
    private String operType;
    @Column(name = "user_id")
    private Long userId;

    public Operation() {
    }

    public Operation(Date operDate, Integer summa, String operType, Long userId) {
        this.operDate = operDate;
        this.summa = summa;
        this.operType = operType;
        this.userId = userId;
    }

    public Operation(Long id, Date operDate, Integer summa, String operType, Long userId) {
        this.id = id;
        this.operDate = operDate;
        this.summa = summa;
        this.operType = operType;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public Date getOperDate() {
        return operDate;
    }

    public void setOperDate(Date operDate) {
        this.operDate = operDate;
    }

    public Integer getSumma() {
        return summa;
    }

    public void setSumma(Integer summa) {
        this.summa = summa;
    }

    public String getOperType() {
        return operType;
    }

    public void setOperType(String operType) {
        this.operType = operType;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
