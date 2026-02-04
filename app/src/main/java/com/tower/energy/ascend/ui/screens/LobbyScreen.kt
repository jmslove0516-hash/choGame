package com.tower.energy.ascend.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tower.energy.ascend.ui.theme.Purple40

@Composable
fun LobbyScreen(
    onStartGame: () -> Unit,
    onOpenShop: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F7FA)) // 밝은 하늘색 배경 (파스텔 톤)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tower Energy Ascend",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF006064)
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        // 세계 지도에서 타워 선택하는 느낌을 주는 버튼
        Button(
            onClick = onStartGame,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF59D)) // 네온 옐로우 느낌의 파스텔
        ) {
            Text(text = "전투 시작 (Start Combat)", color = Color.Black, fontSize = 20.sp)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = onOpenShop,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Purple40)
        ) {
            Text(text = "상점 (Shop)", fontSize = 20.sp)
        }
    }
}
