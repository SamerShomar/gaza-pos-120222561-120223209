package com.gazapos.app.data.dao;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.gazapos.app.data.entity.Product;
import com.gazapos.app.data.entity.ProductUnit;

import java.util.List;

@Dao
public interface ProductDao {

    /**
     * The products list screen. Pass an empty text, a null category or false to skip that filter.
     */
    @Query("SELECT * FROM product "
            + "WHERE (name LIKE '%' || :text || '%' OR code LIKE '%' || :text || '%') "
            + "AND (:categoryId IS NULL OR categoryId = :categoryId) "
            + "AND (:lowStockOnly = 0 OR (isActive = 1 AND quantity <= minStock)) "
            + "ORDER BY isActive DESC, name")
    LiveData<List<Product>> search(String text, @Nullable Long categoryId, boolean lowStockOnly);

    /** The products that can be sold. */
    @Query("SELECT * FROM product WHERE isActive = 1 ORDER BY name")
    LiveData<List<Product>> getActive();

    @Query("SELECT * FROM product WHERE id = :id")
    LiveData<Product> getById(long id);

    /** Reads once. Call it from a background thread only. */
    @Query("SELECT * FROM product WHERE id = :id")
    Product findById(long id);

    @Insert
    long insert(Product product);

    /** Does not touch the quantity, which changes only through the stock methods below. */
    @Query("UPDATE product SET name = :name, code = :code, categoryId = :categoryId, "
            + "buyPrice = :buyPrice, sellPrice = :sellPrice, unit = :unit, minStock = :minStock "
            + "WHERE id = :id")
    void updateDetails(long id, String name, @Nullable String code, long categoryId, long buyPrice,
                       long sellPrice, ProductUnit unit, double minStock);

    @Query("UPDATE product SET isActive = :active WHERE id = :id")
    void setActive(long id, boolean active);

    /** Returns 0 and deletes nothing when the product appears in an invoice. */
    @Query("DELETE FROM product WHERE id = :id "
            + "AND NOT EXISTS (SELECT 1 FROM invoice_item WHERE productId = :id)")
    int deleteIfNeverSold(long id);

    /** Returns 0 and changes nothing when the stock is not enough. */
    @Query("UPDATE product SET quantity = ROUND(quantity - :amount, 3) "
            + "WHERE id = :id AND quantity >= :amount")
    int decreaseStock(long id, double amount);

    @Query("UPDATE product SET quantity = ROUND(quantity + :amount, 3) WHERE id = :id")
    void increaseStock(long id, double amount);

    @Query("UPDATE product SET buyPrice = :buyPrice WHERE id = :id")
    void setBuyPrice(long id, long buyPrice);
}
