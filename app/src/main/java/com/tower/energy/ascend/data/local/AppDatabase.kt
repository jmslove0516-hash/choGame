package com.tower.energy.ascend.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.tower.energy.ascend.data.local.dao.ItemDao
import com.tower.energy.ascend.data.local.entity.ItemEntity

@Database(entities = [ItemEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
}
