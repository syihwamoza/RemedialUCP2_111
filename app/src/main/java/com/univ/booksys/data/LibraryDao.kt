package com.univ.booksys.data

import androidx.room.*
import com.univ.booksys.model.*

@Dao
abstract class LibraryDao {

    // --- TRANSACTION LOGIC (SOAL REMEDIAL) ---
    // Batalkan hapus kategori jika ada buku dipinjam
    
    @Transaction
    open suspend fun deleteCategorySafely(categoryId: Long) {
        // 1. Cek jumlah buku dipinjam di kategori ini
        val borrowedCount = countBorrowedBooksInCategory(categoryId)
        
        if (borrowedCount > 0) {
            // ROLLBACK / Throw Exception agar dibatalkan
            throw IllegalStateException("Gagal: Ada $borrowedCount buku yang sedang dipinjam di kategori ini.")
        } else {
            // 2. Aman, lakukan Soft Delete Kategori
            softDeleteCategory(categoryId)
            
            // 3. Catat Audit Log
            insertLog(AuditLog(tableName = "Category", action = "SOFT_DELETE", details = "Category $categoryId deleted"))
        }
    }

    @Query("""
        SELECT COUNT(*) FROM book_copies bc
        INNER JOIN books b ON bc.bookId = b.bookId
        WHERE b.categoryId = :catId AND bc.status = 'BORROWED' AND bc.isDeleted = 0
    """)
    abstract suspend fun countBorrowedBooksInCategory(catId: Long): Int

    @Query("UPDATE categories SET isDeleted = 1 WHERE categoryId = :id")
    abstract suspend fun softDeleteCategory(id: Long)

    @Insert
    abstract suspend fun insertLog(log: AuditLog)
}
