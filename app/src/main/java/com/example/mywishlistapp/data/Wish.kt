package com.example.mywishlistapp.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wish_table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "wish_title")
    val title: String = "",
    @ColumnInfo(name = "wish_description")
    val description: String = "",
)

object DummyWish{
    val wishList = listOf(
        Wish(title = "Samsung Galaxy S25 Ultra", description = "Android Smartwatch"),
        Wish(title = "Samsung Galaxy Watch 6", description = "Android SmartPhone"),
        Wish(title = "Samsung Galaxy Watch 7", description = "Android Smartwatch"),
    )
}

/*
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val description: String
 */