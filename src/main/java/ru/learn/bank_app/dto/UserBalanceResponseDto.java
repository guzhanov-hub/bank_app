package ru.learn.bank_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserBalanceResponseDto {
    @JsonProperty("balance")
    private Integer balance;
    @JsonProperty("errorReason")
    private String errorReason;

    public UserBalanceResponseDto() {
    }

    public UserBalanceResponseDto(Integer balance, String errorReason) {
        this.balance = balance;
        this.errorReason = errorReason;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public String getErrorReason() {
        return errorReason;
    }

    public void setErrorReason(String errorReason) {
        this.errorReason = errorReason;
    }
}
