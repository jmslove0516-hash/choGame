package com.tower.energy.ascend.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    // 역사적 유물 특징 (예: 이집트 부채꼴 도끼, 로마 흉갑 등)
    val historicalOrigin: String, 
    val type: ItemType,
    var durability: Int,
    var maxDurability: Int,
    var isPendingDestruction: Boolean = false,
    val rarity: ItemRarity
)

enum class ItemType {
    WEAPON, ARMOR, ACCESSORY
}

enum class ItemRarity {
    COMMON, RARE, EPIC, LEGENDARY
}
