package com.gazapos.app.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.gazapos.app.R;
import com.gazapos.app.data.dao.CategoryDao;
import com.gazapos.app.data.dao.CustomerDao;
import com.gazapos.app.data.dao.InvoiceDao;
import com.gazapos.app.data.dao.InvoiceItemDao;
import com.gazapos.app.data.dao.PaymentDao;
import com.gazapos.app.data.dao.ProductDao;
import com.gazapos.app.data.dao.ShopSettingsDao;
import com.gazapos.app.data.dao.StockMovementDao;
import com.gazapos.app.data.entity.Category;
import com.gazapos.app.data.entity.Customer;
import com.gazapos.app.data.entity.Invoice;
import com.gazapos.app.data.entity.InvoiceItem;
import com.gazapos.app.data.entity.Payment;
import com.gazapos.app.data.entity.Product;
import com.gazapos.app.data.entity.ShopSettings;
import com.gazapos.app.data.entity.StockMovement;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
        entities = {
                Category.class,
                Product.class,
                StockMovement.class,
                Customer.class,
                Invoice.class,
                InvoiceItem.class,
                Payment.class,
                ShopSettings.class
        },
        version = 1,
        exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static final String NAME = "gaza_pos.db";
    private static final double DEFAULT_MIN_STOCK = 5;

    /** Every write runs here, never on the main thread. One thread keeps the writes in order. */
    public static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor();

    private static volatile AppDatabase instance;

    public abstract CategoryDao categoryDao();

    public abstract ProductDao productDao();

    public abstract StockMovementDao stockMovementDao();

    public abstract CustomerDao customerDao();

    public abstract InvoiceDao invoiceDao();

    public abstract InvoiceItemDao invoiceItemDao();

    public abstract PaymentDao paymentDao();

    public abstract ShopSettingsDao shopSettingsDao();

    /** The whole app shares one database object. */
    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = build(context.getApplicationContext());
                }
            }
        }
        return instance;
    }

    private static AppDatabase build(Context appContext) {
        return Room.databaseBuilder(appContext, AppDatabase.class, NAME)
                .addCallback(new Callback() {
                    /** Runs once, when the database file is created. */
                    @Override
                    public void onCreate(@NonNull SupportSQLiteDatabase db) {
                        db.execSQL("INSERT INTO shop_settings "
                                        + "(id, shopName, phone, address, defaultMinStock, lowStockAlerts) "
                                        + "VALUES (?, ?, '', '', ?, 1)",
                                new Object[]{
                                        ShopSettings.ROW_ID,
                                        appContext.getString(R.string.default_shop_name),
                                        DEFAULT_MIN_STOCK
                                });
                    }
                })
                .build();
    }
}
