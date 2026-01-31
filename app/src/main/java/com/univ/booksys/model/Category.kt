package com.univ.booksys.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val categoryId: Long = 0,
    val name: String,
    @ColumnInfo(index = true)
    val parentId: Long? = null,
    val description: String? = null,
    val isDeleted: Boolean = false
)
