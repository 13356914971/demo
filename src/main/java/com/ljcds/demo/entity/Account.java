package com.ljcds.demo.entity;

public class Account {
    public volatile int balance;

    public Account(int balance) {
        this.balance = balance;
    }
}