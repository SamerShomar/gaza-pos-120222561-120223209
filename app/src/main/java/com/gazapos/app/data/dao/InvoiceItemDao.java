package com.gazapos.app.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.gazapos.app.data.entity.InvoiceItem;

import java.util.List;

@Dao
public interface InvoiceItemDao {

    @Query("SELECT * FROM invoice_item WHERE invoiceId = :invoiceId ORDER BY id")
    LiveData<List<InvoiceItem>> getByInvoice(long invoiceId);

    /** Reads once. Used to put the stock back when an invoice is returned. */
    @Query("SELECT * FROM invoice_item WHERE invoiceId = :invoiceId ORDER BY id")
    List<InvoiceItem> findByInvoice(long invoiceId);

    @Insert
    void insertAll(List<InvoiceItem> items);
}
