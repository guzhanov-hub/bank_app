package ru.learn.bank_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class OperationDataDto {
    @JsonProperty("operDate")
    private Date operDate;
    @JsonProperty("operType")
    private String operType;
    @JsonProperty("summa")
    private Integer summa;

    public OperationDataDto() {
    }

    public OperationDataDto(Date operDate, String operType, Integer summa) {
        this.operDate = operDate;
        this.operType = operType;
        this.summa = summa;
    }

    public Date getOperDate() {
        return operDate;
    }

    public void setOperDate(Date operDate) {
        this.operDate = operDate;
    }

    public String getOperType() {
        return operType;
    }

    public void setOperType(String operType) {
        this.operType = operType;
    }

    public Integer getSumma() {
        return summa;
    }

    public void setSumma(Integer summa) {
        this.summa = summa;
    }
}
