package com.univ.booksys.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "book_copies",
    foreignKeys = [
        ForeignKey(
            entity = Book::class,
            parentColumns = ["bookId"],
            childColumns = ["bookId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["bookId"])]
)
data class BookCopy(
    @PrimaryKey
    val assetCode: String, // ID Unik (Barcode)
    val bookId: Long,
    val status: BookStatus = BookStatus.AVAILABLE,
    val isDeleted: Boolean = false
)

enum class BookStatus {
    AVAILABLE, BORROWED, LOST, REPAIR
}
