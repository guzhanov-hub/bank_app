package ru.learn.bank_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TransferDto {
    @JsonProperty("sender")
    private Long sender;
    @JsonProperty("recipient")
    private Long recipient;
    @JsonProperty("summa")
    private Integer summa;

    public TransferDto() {
    }

    public Long getSender() {
        return sender;
    }

    public void setSender(Long sender) {
        this.sender = sender;
    }

    public Long getRecipient() {
        return recipient;
    }

    public void setRecipient(Long recipient) {
        this.recipient = recipient;
    }

    public Integer getSumma() {
        return summa;
    }

    public void setSumma(Integer summa) {
        this.summa = summa;
    }
}
