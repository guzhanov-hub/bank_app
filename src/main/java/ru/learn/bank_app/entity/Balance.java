package ru.learn.bank_app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "balance")
public class Balance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "user_id")
    private Long userId;
    @Column(name = "balance")
    private Integer balance;

    public Balance() {
    }

    public Balance(Long userId, Integer balance) {
        this.userId = userId;
        this.balance = balance;
    }

    public Balance(Long id, Long userId, Integer balance) {
        this.id = id;
        this.userId = userId;
        this.balance = balance;
    }

    public Balance(Long userId) {
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
