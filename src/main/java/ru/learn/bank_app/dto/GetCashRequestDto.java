package ru.learn.bank_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GetCashRequestDto {
    @JsonProperty("userId")
    private Long userId;
    @JsonProperty("summa")
    private Integer summa;

    public GetCashRequestDto() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getSumma() {
        return summa;
    }

    public void setSumma(Integer summa) {
        this.summa = summa;
    }
}
