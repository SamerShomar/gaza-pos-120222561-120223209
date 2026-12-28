package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * One part of how an invoice was paid, or a payment on an old debt. An invoice with a split payment
 * has several rows here, and their amounts add up to the invoice total.
 */
@Entity(
        tableName = "payment",
        foreignKeys = {
                @ForeignKey(
                        entity = Invoice.class,
                        parentColumns = "id",
                        childColumns = "invoiceId",
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(
                        entity = Customer.class,
                        parentColumns = "id",
                        childColumns = "customerId",
                        onDelete = ForeignKey.SET_NULL)
        },
        indices = {@Index("invoiceId"), @Index("customerId")})
public class Payment {

    @PrimaryKey(autoGenerate = true)
    public long id;

    /** Null for a payment on a debt. */
    @Nullable
    public Long invoiceId;

    /** Null when the sale has no customer. */
    @Nullable
    public Long customerId;

    /** In agorot. */
    public long amount;

    @NonNull
    public PaymentMethod method;

    /** Name of the bank or the wallet. Null for cash and debt. */
    @Nullable
    public String providerName;

    @Nullable
    public String referenceNo;

    public long dateTime;

    @NonNull
    public PaymentType type;

    public Payment(@Nullable Long invoiceId, @Nullable Long customerId, long amount,
                   @NonNull PaymentMethod method, @Nullable String providerName,
                   @Nullable String referenceNo, long dateTime, @NonNull PaymentType type) {
        this.invoiceId = invoiceId;
        this.customerId = customerId;
        this.amount = amount;
        this.method = method;
        this.providerName = providerName;
        this.referenceNo = referenceNo;
        this.dateTime = dateTime;
        this.type = type;
    }
}
