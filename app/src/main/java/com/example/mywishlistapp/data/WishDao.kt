package com.example.mywishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow



@Dao
interface WishDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addAWish(wishEntity: Wish)

    // Loads all wishes from the database
    @Query("SELECT * FROM wish_table")
    fun getAllWishes(): Flow<List<Wish>>

    @Update
    suspend fun updateAWish(wishEntity: Wish)

    // Get a single wish by ID
    @Query("SELECT * FROM wish_table WHERE id = :id")
    fun getAWishById(id: Long): Flow<Wish>

    @Delete
    suspend fun deleteAWish(wishEntity: Wish)

    // Delete wish by ID
    @Query("DELETE FROM wish_table WHERE id = :id")
    suspend fun deleteAWishesById(id: Long)
}






/*
@Dao
abstract class WishDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun addAWish(wishEntity: Wish)

    // Loads all wishes from the database
    @Query("Select * from wish_table")
    abstract fun getAllWishes(): Flow<List<Wish>>

    @Update()
    abstract suspend fun updateAWish(wishEntity: Wish)

//    @Query("SELECT * FROM wish WHERE id = :id")
//    abstract suspend fun getAWishById(id: Long): Flow<Wish>

    @Query("SELECT * FROM wish_table WHERE id = :id")
    abstract suspend fun getAWishById(id: Long): Flow<Wish>


    @Delete
    abstract suspend fun deleteAWish(wishEntity: Wish)

//    @Query("Delete from `wish_table` where id = :id")
//    abstract fun deleteAWishesById(id:Long): Flow<Wish>

    @Query("DELETE FROM wish_table WHERE id = :id")
    abstract suspend fun deleteAWishesById(id: Long)

    //
}


 */