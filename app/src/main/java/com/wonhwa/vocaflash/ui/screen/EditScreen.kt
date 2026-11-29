package com.wonhwa.vocaflash.ui.screen // screen 폴더 패키지

import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.foundation.rememberScrollState // 스크롤 위치 기억
import androidx.compose.foundation.verticalScroll // 세로 스크롤
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.* // remember, mutableStateOf
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.res.dimensionResource // dimens.xml 읽기
import androidx.compose.ui.res.stringResource // strings.xml 읽기
import androidx.compose.ui.tooling.preview.Preview
import com.wonhwa.vocaflash.R // 리소스 모음 R
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.component.spResource
import com.wonhwa.vocaflash.ui.component.CategoryChips // 카테고리 칩

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // 단어 수정 화면
fun EditScreen(
    word: StudyWord, // 수정할 원래 단어
    categories: List<String>, // 선택 가능한 카테고리들
    onSave: (StudyWord) -> Unit, // 저장 시 수정본 전달
    onBack: () -> Unit // 뒤로(취소)
) {
    var english by remember { mutableStateOf(word.word) } // 영어 입력값
    var korean by remember { mutableStateOf(word.meaning) } // 뜻 입력값
    var category by remember { mutableStateOf(word.category) } // 선택된 카테고리
    var showError by remember { mutableStateOf(false) } // 빈칸 에러 표시 여부

    Scaffold( // 기본 화면 틀
        modifier = Modifier.fillMaxSize(), // 전체 크기
        topBar = { // 상단바
            TopAppBar(
                title = { Text(stringResource(R.string.edit_title)) }, // 제목
                navigationIcon = { // 왼쪽 영역
                    TextButton(onClick = onBack) { Text(stringResource(R.string.btn_cancel_arrow), fontSize = spResource(R.dimen.text_body)) } // 취소
                }
            )
        }
    ) { innerPadding -> // 상단바 여백
        Column( // 세로 배치
            modifier = Modifier
                .fillMaxSize() // 가득
                .padding(innerPadding) // 상단바 여백
                .imePadding() // 키보드에 안 가려지게
                .verticalScroll(rememberScrollState()) // 스크롤
                .padding(dimensionResource(R.dimen.space_l)) // 가장자리 여백
        ) {
            Text(stringResource(R.string.label_category), fontSize = spResource(R.dimen.text_body)) // 안내 글자
            CategoryChips( // 카테고리 선택 칩
                categories = categories, // 목록
                selected = category, // 현재 선택
                onSelect = { category = it } // 누르면 변경
            )
            Spacer(Modifier.height(dimensionResource(R.dimen.space_m))) // 간격

            OutlinedTextField( // 영어 입력칸
                value = english, // 현재 값
                onValueChange = { english = it }, // 입력 반영
                label = { Text(stringResource(R.string.label_english)) }, // 칸 이름
                singleLine = true, // 한 줄
                isError = showError && english.isBlank(), // 비었으면 빨간색
                modifier = Modifier.fillMaxWidth() // 가로 가득
            )
            if (showError && english.isBlank()) { // 비었을 때만
                Text(stringResource(R.string.error_word), color = MaterialTheme.colorScheme.error, fontSize = spResource(R.dimen.text_small)) // 안내
            }
            Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격

            OutlinedTextField( // 뜻 입력칸
                value = korean, // 현재 값
                onValueChange = { korean = it }, // 입력 반영
                label = { Text(stringResource(R.string.label_korean)) }, // 칸 이름
                singleLine = true, // 한 줄
                isError = showError && korean.isBlank(), // 비었으면 빨간색
                modifier = Modifier.fillMaxWidth() // 가로 가득
            )
            if (showError && korean.isBlank()) { // 비었을 때만
                Text(stringResource(R.string.error_meaning), color = MaterialTheme.colorScheme.error, fontSize = spResource(R.dimen.text_small)) // 안내
            }
            Spacer(Modifier.height(dimensionResource(R.dimen.space_m))) // 간격

            Button( // 저장 버튼
                onClick = { // 눌렀을 때
                    if (english.isBlank() || korean.isBlank()) { // 빈칸이면
                        showError = true // 에러 표시 (저장 안 함)
                    } else { // 정상이면
                        onSave(word.copy(category = category, word = english.trim(), meaning = korean.trim())) // 수정본 전달
                    }
                },
                modifier = Modifier.heightIn(min = dimensionResource(R.dimen.touch_min)) // 터치 영역
            ) {
                Text(stringResource(R.string.btn_save_edit), fontSize = spResource(R.dimen.text_body)) // 글자
            }
        }
    }
}
@Preview(showBackground = true, name = "단어 수정 화면")
@Composable
fun EditScreenPreview() {
    MaterialTheme {
        EditScreen(
            word = StudyWord(
                id = 1,
                category = "토익",
                word = "Apple",
                meaning = "사과"
            ),
            categories = listOf("토익", "일상", "비즈니스", "여행"),
            onSave = {},
            onBack = {}
        )
    }
}
