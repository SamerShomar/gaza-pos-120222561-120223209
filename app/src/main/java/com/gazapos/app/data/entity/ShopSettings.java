package com.gazapos.app.data.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/** The table has a single row, whose id is always {@link #ROW_ID}. */
@Entity(tableName = "shop_settings")
public class ShopSettings {

    public static final long ROW_ID = 1;

    @PrimaryKey
    public long id = ROW_ID;

    @NonNull
    public String shopName;

    @NonNull
    public String phone;

    @NonNull
    public String address;

    /** The minStock that a new product starts with. */
    public double defaultMinStock;

    public boolean lowStockAlerts;

    public ShopSettings(@NonNull String shopName, @NonNull String phone, @NonNull String address,
                        double defaultMinStock, boolean lowStockAlerts) {
        this.shopName = shopName;
        this.phone = phone;
        this.address = address;
        this.defaultMinStock = defaultMinStock;
        this.lowStockAlerts = lowStockAlerts;
    }
}
