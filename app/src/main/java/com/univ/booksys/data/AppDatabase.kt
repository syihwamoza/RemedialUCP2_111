package com.univ.booksys.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.univ.booksys.model.*

@Database(
    entities = [
        Category::class, 
        Book::class, 
        Author::class, 
        BookCopy::class, 
        BookAuthor::class, 
        AuditLog::class
    ], 
    version = 2, 
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
    abstract fun libraryDao(): LibraryDao
}
