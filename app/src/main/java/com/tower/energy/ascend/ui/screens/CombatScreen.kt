package com.tower.energy.ascend.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tower.energy.ascend.ui.MainViewModel

@Composable
fun CombatScreen(
    viewModel: MainViewModel,
    onEndCombat: () -> Unit
) {
    val energy by viewModel.energy.collectAsState()
    val animatedEnergy by animateFloatAsState(targetValue = energy / 100f, label = "energy")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFB2EBF2)) // 아포칼립스지만 밝은 톤
            .padding(16.dp)
    ) {
        // 상단 에너지 바
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)
        ) {
            Text(text = "Energy", modifier = Modifier.padding(end = 8.dp))
            LinearProgressIndicator(
                progress = animatedEnergy,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(20.dp)
                    .clip(RoundedCornerShape(10.dp)),
                color = Color(0xFFFFEB3B), // 밝은 노랑
                trackColor = Color.White
            )
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // 전투 시뮬레이션 버튼 (임시)
        Button(
            onClick = { viewModel.addEnergy(20f) },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = "적 처치 (Charge Energy)")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onEndCombat,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = "전투 종료")
        }
        
        Spacer(modifier = Modifier.weight(1f))
    }
}
