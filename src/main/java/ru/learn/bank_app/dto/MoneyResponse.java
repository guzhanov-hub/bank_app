package ru.learn.bank_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MoneyResponse {
    @JsonProperty("result")
    private Integer result;
    @JsonProperty("errorReason")
    private String errorReason;

    public MoneyResponse() {
    }

    public MoneyResponse(Integer result, String errorReason) {
        this.result = result;
        this.errorReason = errorReason;
    }

    public Integer getResult() {
        return result;
    }

    public void setResult(Integer result) {
        this.result = result;
    }

    public String getErrorReason() {
        return errorReason;
    }

    public void setErrorReason(String errorReason) {
        this.errorReason = errorReason;
    }
}
