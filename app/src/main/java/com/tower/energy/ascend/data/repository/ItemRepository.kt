package com.tower.energy.ascend.data.repository

import com.tower.energy.ascend.data.local.dao.ItemDao
import com.tower.energy.ascend.data.local.entity.ItemEntity
import kotlinx.coroutines.flow.Flow

class ItemRepository(private val itemDao: ItemDao) {

    val activeItems: Flow<List<ItemEntity>> = itemDao.getAllActiveItems()
    val pendingDestructionItems: Flow<List<ItemEntity>> = itemDao.getPendingDestructionItems()

    suspend fun insertItem(item: ItemEntity) {
        itemDao.insertItem(item)
    }
    
    suspend fun decreaseDurability(item: ItemEntity, amount: Int) {
        val newDurability = (item.durability - amount).coerceAtLeast(0)
        item.durability = newDurability
        
        if (newDurability == 0) {
            item.isPendingDestruction = true
        }
        
        itemDao.updateItem(item)
    }
    
    suspend fun permamentlyDestroyItem(item: ItemEntity) {
        itemDao.deleteItem(item)
    }
}
