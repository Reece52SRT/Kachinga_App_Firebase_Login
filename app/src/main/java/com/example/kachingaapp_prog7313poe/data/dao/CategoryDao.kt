package com.example.kachingaapp_prog7313poe.data.dao

import androidx.room.*
import com.example.kachingaapp_prog7313poe.data.entity.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: Category)

    @Query("SELECT COUNT(*) FROM categories")
    suspend fun getStaticCategoriesCount(): Int

    @Delete
    suspend fun deleteCategory(category: Category)

    @Update
    suspend fun updateCategory(category: Category)

    // FIXED: Changed 'userId = 0' to look for empty strings 'userId = '''
    @Query("SELECT * FROM categories WHERE userId = :userId OR userId = '' ORDER BY name ASC")
    fun getAllCategories(userId: String): Flow<List<Category>>

    // FIXED: Changed 'userId = 0' to look for empty strings 'userId = '''
    @Query("SELECT * FROM categories WHERE (userId = :userId OR userId = '') AND isExpense = :isExpense ORDER BY name ASC")
    fun getCategoriesByType(userId: String, isExpense: Boolean): Flow<List<Category>>

    @Query("SELECT COUNT(*) FROM categories WHERE userId = :userId")
    suspend fun getUserCategoryCount(userId: String): Int

    @Query("SELECT COUNT(*) FROM categories")
    suspend fun getCategoryCount(): Int
}