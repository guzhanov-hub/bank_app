package ru.learn.bank_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MainErrorDto {
    @JsonProperty("error")
    private ErrorDto error;

    public MainErrorDto() {
    }

    public MainErrorDto(ErrorDto error) {
        this.error = error;
    }

    public ErrorDto getError() {
        return error;
    }

    public void setError(ErrorDto error) {
        this.error = error;
    }
}
