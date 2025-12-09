package ru.learn.bank_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class GetOperationListResponseDto {
    @JsonProperty("data")
    private List<OperationDataDto> data;


    public GetOperationListResponseDto() {
    }

    public GetOperationListResponseDto(List<OperationDataDto> data) {
        this.data = data;
    }

    public List<OperationDataDto> getData() {
        return data;
    }

    public void setData(List<OperationDataDto> data) {
        this.data = data;
    }
}
