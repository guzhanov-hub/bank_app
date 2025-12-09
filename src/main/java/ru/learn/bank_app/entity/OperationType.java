package ru.learn.bank_app.entity;

public enum OperationType {
    TRANSFER_MINUS("Перевод списание"),
    TRANSFER_PLUS("Перевод пополнение"),
    TAKE_MONEY("Снятие наличных"),
    ADD_MONEY("Пополнение");


    private final String name;

    OperationType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
