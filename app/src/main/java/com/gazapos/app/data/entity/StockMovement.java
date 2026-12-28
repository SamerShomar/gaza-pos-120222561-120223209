package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** One change in the stock of a product. The sum of all changes equals the product's quantity. */
@Entity(
        tableName = "stock_movement",
        foreignKeys = @ForeignKey(
                entity = Product.class,
                parentColumns = "id",
                childColumns = "productId",
                onDelete = ForeignKey.CASCADE),
        indices = @Index("productId"))
public class StockMovement {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long productId;

    /** Positive when stock comes in, negative when it goes out. */
    public double change;

    @NonNull
    public MovementReason reason;

    /** Details for the merchant, for example "damaged" on an ADJUST. */
    @Nullable
    public String note;

    public long dateTime;

    public StockMovement(long productId, double change, @NonNull MovementReason reason,
                         @Nullable String note, long dateTime) {
        this.productId = productId;
        this.change = change;
        this.reason = reason;
        this.note = note;
        this.dateTime = dateTime;
    }
}
