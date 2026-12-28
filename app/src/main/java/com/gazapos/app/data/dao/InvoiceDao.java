package com.gazapos.app.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.gazapos.app.data.entity.Invoice;
import com.gazapos.app.data.entity.PaymentMethod;

import java.util.List;

/** In the date filters, "from" is included and "to" is not. */
@Dao
public interface InvoiceDao {

    @Query("SELECT * FROM invoice WHERE dateTime >= :from AND dateTime < :to "
            + "ORDER BY dateTime DESC, id DESC")
    LiveData<List<Invoice>> getAll(long from, long to);

    /** An invoice with a split payment is found under every method it was paid with. */
    @Query("SELECT * FROM invoice WHERE dateTime >= :from AND dateTime < :to "
            + "AND EXISTS (SELECT 1 FROM payment "
            + "WHERE payment.invoiceId = invoice.id AND payment.method = :method) "
            + "ORDER BY dateTime DESC, id DESC")
    LiveData<List<Invoice>> getByMethod(PaymentMethod method, long from, long to);

    @Query("SELECT * FROM invoice WHERE customerId = :customerId ORDER BY dateTime DESC, id DESC")
    LiveData<List<Invoice>> getByCustomer(long customerId);

    @Query("SELECT * FROM invoice ORDER BY dateTime DESC, id DESC LIMIT :count")
    LiveData<List<Invoice>> getLatest(int count);

    @Query("SELECT * FROM invoice WHERE id = :id")
    LiveData<Invoice> getById(long id);

    /** Reads once. Call it from a background thread only. */
    @Query("SELECT * FROM invoice WHERE id = :id")
    Invoice findById(long id);

    @Query("SELECT COALESCE(MAX(number), 0) + 1 FROM invoice")
    long nextNumber();

    @Insert
    long insert(Invoice invoice);

    /** Returns 0 and changes nothing when the invoice was already returned. */
    @Query("UPDATE invoice SET status = 'RETURNED' WHERE id = :id AND status = 'DONE'")
    int markReturned(long id);
}
