package com.univ.booksys.model

import androidx.room.Entity

@Entity(
    tableName = "book_authors",
    primaryKeys = ["bookId", "authorId"]
)
data class BookAuthor(
    val bookId: Long,
    val authorId: Long
)
