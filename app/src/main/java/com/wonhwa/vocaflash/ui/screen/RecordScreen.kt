package com.wonhwa.vocaflash.ui.screen // ui 폴더 패키지

import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.Composable // Composable 표시
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.unit.dp // dp 단위
import androidx.compose.ui.unit.sp // sp 단위
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.componet.WordList

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // S-02 단어 기록 화면
fun RecordScreen(
    category: String?, // 보고 있는 카테고리 (null=미분류)
    words: List<StudyWord>, // 그 카테고리의 단어들
    onBack: () -> Unit, // 뒤로 버튼
    onEdit: (StudyWord) -> Unit, // 수정 버튼
    onDelete: (StudyWord) -> Unit // 삭제 버튼
) {
    Scaffold( // 기본 화면 틀
        modifier = Modifier.fillMaxSize(), // 전체 크기
        topBar = { // 상단바
            TopAppBar(
                title = { Text(category ?: "미분류") }, // 제목 = 카테고리명
                navigationIcon = { // 왼쪽 뒤로가기 영역
                    TextButton(onClick = onBack) { Text("← 뒤로", fontSize = 16.sp) } // 뒤로 버튼
                }
            )
        }
    ) { innerPadding -> // 상단바 여백
        WordList( // 기존 단어 목록 부품 재사용
            title = "${category ?: "미분류"} (${words.size}개)", // 제목 + 개수
            words = words, // 단어들
            onEdit = onEdit, // 수정 동작
            onDelete = onDelete, // 삭제 동작
            modifier = Modifier
                .fillMaxSize() // 가득 채움
                .padding(innerPadding) // 상단바 여백
                .padding(16.dp) // 가장자리 여백
        )
    }
}
