package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** Amounts are in agorot. dateTime is in milliseconds. */
@Entity(
        tableName = "invoice",
        // SET_NULL: deleting a customer keeps the old invoices.
        foreignKeys = @ForeignKey(
                entity = Customer.class,
                parentColumns = "id",
                childColumns = "customerId",
                onDelete = ForeignKey.SET_NULL),
        indices = {
                @Index(value = "number", unique = true),
                @Index("customerId"),
                @Index("dateTime")
        })
public class Invoice {

    @PrimaryKey(autoGenerate = true)
    public long id;

    /** The number shown to the merchant and the customer. */
    public long number;

    public long dateTime;

    /** Null when the sale has no customer. */
    @Nullable
    public Long customerId;

    /** Copy of the name, so the invoice still shows it after the customer is deleted. */
    @Nullable
    public String customerName;

    public long subtotal;
    public long discount;
    public long total;

    @NonNull
    public PaymentMethod paymentMethod;

    @NonNull
    public InvoiceStatus status = InvoiceStatus.DONE;

    public Invoice(long number, long dateTime, @Nullable Long customerId,
                   @Nullable String customerName, long subtotal, long discount, long total,
                   @NonNull PaymentMethod paymentMethod) {
        this.number = number;
        this.dateTime = dateTime;
        this.customerId = customerId;
        this.customerName = customerName;
        this.subtotal = subtotal;
        this.discount = discount;
        this.total = total;
        this.paymentMethod = paymentMethod;
    }
}
