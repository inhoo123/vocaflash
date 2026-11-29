package com.wonhwa.vocaflash.ui.screen // screen 폴더 패키지

import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.* // remember, mutableStateOf
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.res.dimensionResource // dimens.xml 읽기
import androidx.compose.ui.res.stringResource // strings.xml 읽기
import androidx.compose.ui.tooling.preview.Preview
import com.wonhwa.vocaflash.R // 리소스 모음 R
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.component.WordList // 단어 목록 부품
import com.wonhwa.vocaflash.ui.component.spResource // sp 도우미

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // S-02 단어 기록 화면
fun RecordScreen(
    category: String?, // 보고 있는 카테고리 (null=미분류)
    words: List<StudyWord>, // 그 카테고리의 단어들
    onBack: () -> Unit, // 뒤로 버튼
    onEdit: (StudyWord) -> Unit, // 수정 버튼
    onDelete: (StudyWord) -> Unit, // 삭제 확정 시 실행
    onStartFlash: (Boolean) -> Unit // 플래시카드 시작 (true=랜덤)
) {
    var deleteTarget by remember { mutableStateOf<StudyWord?>(null) } // 삭제 확인 대기 단어
    val categoryName = category ?: stringResource(R.string.uncategorized) // 화면에 보일 카테고리 이름

    Scaffold( // 기본 화면 틀
        modifier = Modifier.fillMaxSize(), // 전체 크기
        topBar = { // 상단바
            TopAppBar(
                title = { Text(categoryName) }, // 제목 = 카테고리명
                navigationIcon = { // 왼쪽 영역
                    TextButton(onClick = onBack) { Text(stringResource(R.string.btn_back), fontSize = spResource(R.dimen.text_body)) } // 뒤로
                }
            )
        }
    ) { innerPadding -> // 상단바 여백
        Column( // 목록 + 하단 버튼
            modifier = Modifier
                .fillMaxSize() // 가득
                .padding(innerPadding) // 상단바 여백
                .padding(dimensionResource(R.dimen.space_l)) // 가장자리 여백
        ) {
            WordList( // 단어 목록 부품
                title = stringResource(R.string.list_title, categoryName, words.size), // 제목 + 개수
                words = words, // 단어들
                onEdit = onEdit, // 수정 동작
                onDelete = { deleteTarget = it }, // 삭제는 확인 창 대상으로 저장
                modifier = Modifier.weight(1f) // 남는 공간 차지
            )
            if (words.isNotEmpty()) { // 단어가 있을 때만 학습 버튼
                Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
                Row(modifier = Modifier.fillMaxWidth()) { // 버튼 두 개 가로 배치
                    Button( // 순서대로 학습
                        onClick = { onStartFlash(false) }, // 순서대로 시작
                        modifier = Modifier.weight(1f).heightIn(min = dimensionResource(R.dimen.touch_min)) // 절반 너비
                    ) { Text(stringResource(R.string.btn_study_order), fontSize = spResource(R.dimen.text_body)) } // 글자
                    Spacer(Modifier.width(dimensionResource(R.dimen.space_s))) // 간격
                    Button( // 랜덤 학습
                        onClick = { onStartFlash(true) }, // 랜덤 시작
                        modifier = Modifier.weight(1f).heightIn(min = dimensionResource(R.dimen.touch_min)) // 절반 너비
                    ) { Text(stringResource(R.string.btn_study_random), fontSize = spResource(R.dimen.text_body)) } // 글자
                }
            }
        }
    }

    val target = deleteTarget // 삭제 대상을 안전하게 복사
    if (target != null) { // 삭제 대상이 있으면 확인 창
        AlertDialog( // 확인 다이얼로그
            onDismissRequest = { deleteTarget = null }, // 창 밖 누르면 닫기
            title = { Text(stringResource(R.string.delete_dialog_title)) }, // 제목
            text = { Text(stringResource(R.string.delete_dialog_message, target.word)) }, // 내용
            confirmButton = { // 확인 버튼
                TextButton(onClick = { // 눌렀을 때
                    onDelete(target) // 진짜 삭제
                    deleteTarget = null // 창 닫기
                }) { Text(stringResource(R.string.btn_delete), fontSize = spResource(R.dimen.text_body)) } // 글자
            },
            dismissButton = { // 취소 버튼
                TextButton(onClick = { deleteTarget = null }) { Text(stringResource(R.string.btn_cancel), fontSize = spResource(R.dimen.text_body)) } // 창만 닫기
            }
        )
    }
}
@Preview(showBackground = true, name = "S-02 단어 목록 화면")
@Composable
fun RecordScreenPreview() {
    MaterialTheme {
        RecordScreen(
            category = "토익",
            words = listOf(
                StudyWord(id = 1, category = "토익", word = "Apple", meaning = "사과"),
                StudyWord(id = 2, category = "토익", word = "Banana", meaning = "바나나")
            ),
            onBack = {},
            onEdit = {},
            onDelete = {},
            onStartFlash = {}
        )
    }
}

@Preview(showBackground = true, name = "S-02 단어 없음")
@Composable
fun RecordScreenEmptyPreview() {
    MaterialTheme {
        RecordScreen(
            category = "여행",
            words = emptyList(), // 단어가 없으면 학습 버튼이 숨겨져야 함
            onBack = {},
            onEdit = {},
            onDelete = {},
            onStartFlash = {}
        )
    }
}
