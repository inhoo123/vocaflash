package com.wonhwa.vocaflash.ui.screen // screen 폴더 패키지

import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.* // remember, mutableStateOf
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.unit.dp // dp 단위
import androidx.compose.ui.unit.sp // sp 단위
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.componet.WordList // 단어 목록 부품

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // S-02 단어 기록 화면
fun RecordScreen(
    category: String?, // 보고 있는 카테고리 (null=미분류)
    words: List<StudyWord>, // 그 카테고리의 단어들
    onBack: () -> Unit, // 뒤로 버튼
    onEdit: (StudyWord) -> Unit, // 수정 버튼
    onDelete: (StudyWord) -> Unit // 삭제 확정 시 실행
) {
    var deleteTarget by remember { mutableStateOf<StudyWord?>(null) } // 삭제 확인 대기 중인 단어 (null이면 창 없음)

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
        WordList( // 단어 목록 부품
            title = "${category ?: "미분류"} (${words.size}개)", // 제목 + 개수
            words = words, // 단어들
            onEdit = onEdit, // 수정 동작
            onDelete = { deleteTarget = it }, // 삭제 버튼은 바로 지우지 않고 확인 창 대상으로 저장
            modifier = Modifier
                .fillMaxSize() // 가득
                .padding(innerPadding) // 상단바 여백
                .padding(16.dp) // 가장자리 여백
        )
    }

    val target = deleteTarget // 삭제 대상을 안전하게 복사
    if (target != null) { // 삭제 대상이 있으면 확인 창 표시
        AlertDialog( // 확인 다이얼로그
            onDismissRequest = { deleteTarget = null }, // 창 밖을 누르면 닫기
            title = { Text("삭제할까요?") }, // 제목
            text = { Text("\"${target.word}\" 단어를 삭제합니다.") }, // 내용
            confirmButton = { // 확인 버튼
                TextButton(onClick = { // 눌렀을 때
                    onDelete(target) // 진짜 삭제 실행
                    deleteTarget = null // 창 닫기
                }) { Text("삭제", fontSize = 16.sp) } // 버튼 글자
            },
            dismissButton = { // 취소 버튼
                TextButton(onClick = { deleteTarget = null }) { Text("취소", fontSize = 16.sp) } // 창만 닫기
            }
        )
    }
}
