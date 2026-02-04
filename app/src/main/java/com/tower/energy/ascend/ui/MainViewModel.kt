package com.tower.energy.ascend.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tower.energy.ascend.data.local.entity.ItemEntity
import com.tower.energy.ascend.data.repository.ItemRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val repository: ItemRepository) : ViewModel() {

    // 에너지 시스템
    private val _energy = MutableStateFlow(0f)
    val energy: StateFlow<Float> = _energy.asStateFlow()
    
    private val maxEnergy = 100f
    
    // 게임 상태
    private val _gameState = MutableStateFlow(GameState.LOBBY)
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    // 3지선다 스킬 선택
    private val _skillOptions = MutableStateFlow<List<String>>(emptyList())
    val skillOptions: StateFlow<List<String>> = _skillOptions.asStateFlow()

    fun addEnergy(amount: Float) {
        _energy.value = (_energy.value + amount).coerceAtMost(maxEnergy)
        if (_energy.value >= maxEnergy) {
            // 웨이브 종료 또는 스킬 선택 트리거
            triggerSkillSelection()
        }
    }
    
    private fun triggerSkillSelection() {
        _skillOptions.value = listOf("공격력 증가", "체력 회복", "에너지 충전 속도 증가") // 예시
        _gameState.value = GameState.SKILL_SELECT
    }
    
    fun selectSkill(skill: String) {
        // 스킬 적용 로직
        _energy.value = 0f
        _gameState.value = GameState.COMBAT
        _skillOptions.value = emptyList()
    }
    
    fun useItem(item: ItemEntity) {
        viewModelScope.launch {
            repository.decreaseDurability(item, 1)
        }
    }
    
    fun onConfirmDestruction(item: ItemEntity) {
        viewModelScope.launch {
            repository.permamentlyDestroyItem(item)
        }
    }
}

enum class GameState {
    LOBBY, COMBAT, SKILL_SELECT, RESULT
}
