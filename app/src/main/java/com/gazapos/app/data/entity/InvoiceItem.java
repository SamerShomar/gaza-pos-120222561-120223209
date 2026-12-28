package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * One line of an invoice. The name and both prices are copied from the product at the time of the
 * sale, so editing the product later does not change old invoices or their profit.
 */
@Entity(
        tableName = "invoice_item",
        foreignKeys = {
                @ForeignKey(
                        entity = Invoice.class,
                        parentColumns = "id",
                        childColumns = "invoiceId",
                        onDelete = ForeignKey.CASCADE),
                // RESTRICT: a product that appears in an invoice cannot be deleted.
                @ForeignKey(
                        entity = Product.class,
                        parentColumns = "id",
                        childColumns = "productId",
                        onDelete = ForeignKey.RESTRICT)
        },
        indices = {@Index("invoiceId"), @Index("productId")})
public class InvoiceItem {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long invoiceId;
    public long productId;

    @NonNull
    public String productName;

    public double quantity;
    public long unitPrice;
    public long buyPrice;

    public InvoiceItem(long invoiceId, long productId, @NonNull String productName,
                       double quantity, long unitPrice, long buyPrice) {
        this.invoiceId = invoiceId;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.buyPrice = buyPrice;
    }
}
