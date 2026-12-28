package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** Prices are in agorot: 12.50 shekels is stored as 1250. */
@Entity(
        tableName = "product",
        // RESTRICT: a category that has products cannot be deleted.
        foreignKeys = @ForeignKey(
                entity = Category.class,
                parentColumns = "id",
                childColumns = "categoryId",
                onDelete = ForeignKey.RESTRICT),
        indices = {
                @Index("categoryId"),
                @Index(value = "code", unique = true)
        })
public class Product {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String name;

    /** Optional. Save null, not an empty text, when there is no code. */
    @Nullable
    public String code;

    public long categoryId;
    public long buyPrice;
    public long sellPrice;
    public double quantity;

    @NonNull
    public ProductUnit unit;

    public double minStock;
    public boolean isActive = true;

    public Product(@NonNull String name, @Nullable String code, long categoryId, long buyPrice,
                   long sellPrice, double quantity, @NonNull ProductUnit unit, double minStock) {
        this.name = name;
        this.code = code;
        this.categoryId = categoryId;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.quantity = quantity;
        this.unit = unit;
        this.minStock = minStock;
    }
}
