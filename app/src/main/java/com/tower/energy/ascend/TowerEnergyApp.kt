package com.tower.energy.ascend

import android.app.Application
import androidx.room.Room
import com.tower.energy.ascend.data.local.AppDatabase
// import com.google.firebase.FirebaseApp // FirebaseInitProvider가 자동으로 처리함

class TowerEnergyApp : Application() {
    
    lateinit var database: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        // Room Database 초기화
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "tower_energy.db"
        ).build()
        
        // Firebase는 기본적으로 자동 초기화되지만, 필요한 경우 여기서 설정 가능
    }
}
