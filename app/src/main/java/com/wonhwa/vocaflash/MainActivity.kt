package com.wonhwa.vocaflash // 패키지명

import android.os.Bundle // 액티비티 시작에 필요한 Bundle
import androidx.activity.ComponentActivity // 기본 액티비티 클래스
import androidx.activity.compose.setContent // Compose 화면 설정 함수
import androidx.activity.enableEdgeToEdge // 화면 전체 사용
import androidx.compose.material3.MaterialTheme // 기본 테마
import com.wonhwa.vocaflash.ui.screen.VocaScreen // ui 폴더의 메인 화면을 가져옴

class MainActivity : ComponentActivity() { // 앱이 시작될 때 실행되는 메인 액티비티
    override fun onCreate(savedInstanceState: Bundle?) { // 액티비티가 만들어질 때 호출
        super.onCreate(savedInstanceState) // 부모 클래스의 기본 동작 실행
        enableEdgeToEdge() // 화면 끝까지 사용하도록 설정
        setContent { // 여기부터 Compose 화면 시작
            MaterialTheme { // 기본 머티리얼 테마 적용
                VocaScreen() // 단어장 화면 표시
            }
        }
    }
}
