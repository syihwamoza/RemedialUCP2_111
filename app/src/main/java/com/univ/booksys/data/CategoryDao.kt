package com.univ.booksys.data

import androidx.room.*
import com.univ.booksys.model.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Insert
    suspend fun insert(category: Category)

    @Update
    suspend fun update(category: Category)

    @Query("SELECT * FROM categories WHERE isDeleted = 0")
    fun getAllCategories(): Flow<List<Category>>

    @Query("WITH RECURSIVE CategoryTree AS (SELECT categoryId, parentId FROM categories WHERE categoryId = :newParentId UNION ALL SELECT c.categoryId, c.parentId FROM categories c INNER JOIN CategoryTree ct ON c.categoryId = ct.parentId) SELECT COUNT(*) FROM CategoryTree WHERE categoryId = :targetCategoryId")
    suspend fun isCircularReference(targetCategoryId: Long, newParentId: Long): Int
}
