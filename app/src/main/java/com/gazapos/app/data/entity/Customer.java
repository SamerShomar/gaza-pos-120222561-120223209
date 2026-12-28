package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "customer")
public class Customer {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String name;

    @NonNull
    public String phone;

    @Nullable
    public String notes;

    /** In agorot. Positive: the customer owes the shop. Negative: the shop owes the customer. */
    public long debtBalance;

    /** Time of the debt reminder in milliseconds, or null when there is no reminder. */
    @Nullable
    public Long reminderDate;

    public Customer(@NonNull String name, @NonNull String phone, @Nullable String notes) {
        this.name = name;
        this.phone = phone;
        this.notes = notes;
    }
}
