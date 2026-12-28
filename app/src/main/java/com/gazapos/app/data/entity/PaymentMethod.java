package com.gazapos.app.data.entity;

/** SPLIT is used on the invoice only. Its payment rows hold the real methods. */
public enum PaymentMethod {
    CASH, BANK, WALLET, DEBT, SPLIT
}
