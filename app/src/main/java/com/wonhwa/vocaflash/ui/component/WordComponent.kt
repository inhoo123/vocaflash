package com.wonhwa.vocaflash.ui.component

import androidx.compose.material3.* // Material3 부품
import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.foundation.lazy.LazyColumn // 세로 스크롤 목록
import androidx.compose.foundation.lazy.items // 목록 반복
import androidx.compose.runtime.Composable // Composable 표시
import androidx.compose.ui.Alignment // 정렬
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.res.dimensionResource // dimens.xml 읽기
import androidx.compose.ui.res.stringResource // strings.xml 읽기
import androidx.compose.ui.text.font.FontWeight // 글자 굵기
import androidx.compose.ui.tooling.preview.Preview
import com.wonhwa.vocaflash.R // 리소스 모음 R
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.component.spResource

@Composable // 단어/뜻 입력 폼
fun WordForm(
    english: String, // 영어 입력값
    korean: String, // 뜻 입력값
    isEditing: Boolean, // 수정 모드 여부
    showError: Boolean, // 에러 표시 여부
    onEnglishChange: (String) -> Unit, // 영어 변경
    onKoreanChange: (String) -> Unit, // 뜻 변경
    onSave: () -> Unit, // 저장 버튼
    onCancel: () -> Unit // 취소 버튼
) {
    Column { // 세로 배치
        Text( // 모드 안내
            text = stringResource(if (isEditing) R.string.word_form_edit_title else R.string.word_form_add_title), // 모드별 글자
            fontSize = spResource(R.dimen.text_title), // 글자 크기
            fontWeight = FontWeight.Bold // 굵게
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
        OutlinedTextField( // 영어 입력칸
            value = english, // 현재 값
            onValueChange = onEnglishChange, // 바뀌면 부모에게 알림
            label = { Text(stringResource(R.string.label_english)) }, // 칸 이름
            singleLine = true, // 한 줄
            isError = showError && english.isBlank(), // 비었으면 빨간색
            modifier = Modifier.fillMaxWidth() // 가로 가득
        )
        if (showError && english.isBlank()) { // 영어가 비었을 때만
            Text(stringResource(R.string.error_word), color = MaterialTheme.colorScheme.error, fontSize = spResource(R.dimen.text_small)) // 안내
        }
        Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
        OutlinedTextField( // 뜻 입력칸
            value = korean, // 현재 값
            onValueChange = onKoreanChange, // 바뀌면 부모에게 알림
            label = { Text(stringResource(R.string.label_korean)) }, // 칸 이름
            singleLine = true, // 한 줄
            isError = showError && korean.isBlank(), // 비었으면 빨간색
            modifier = Modifier.fillMaxWidth() // 가로 가득
        )
        if (showError && korean.isBlank()) { // 뜻이 비었을 때만
            Text(stringResource(R.string.error_meaning), color = MaterialTheme.colorScheme.error, fontSize = spResource(R.dimen.text_small)) // 안내
        }
        Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
        Row { // 버튼 가로 배치
            Button(onClick = onSave, modifier = Modifier.heightIn(min = dimensionResource(R.dimen.touch_min))) { // 저장 버튼
                Text(stringResource(if (isEditing) R.string.btn_save_edit else R.string.btn_save), fontSize = spResource(R.dimen.text_body)) // 글자
            }
            if (isEditing) { // 수정 중일 때만
                Spacer(Modifier.width(dimensionResource(R.dimen.space_s))) // 가로 간격
                OutlinedButton(onClick = onCancel, modifier = Modifier.heightIn(min = dimensionResource(R.dimen.touch_min))) { // 취소 버튼
                    Text(stringResource(R.string.btn_cancel), fontSize = spResource(R.dimen.text_body)) // 글자
                }
            }
        }
    }
}

@Composable // 단어 목록
fun WordList(
    title: String, // 목록 제목
    words: List<StudyWord>, // 보여줄 단어들
    onEdit: (StudyWord) -> Unit, // 수정 버튼
    onDelete: (StudyWord) -> Unit, // 삭제 버튼
    modifier: Modifier = Modifier // 바깥에서 크기 지정
) {
    Column(modifier = modifier) { // 세로 배치
        Text(title, fontSize = spResource(R.dimen.text_title), fontWeight = FontWeight.Bold) // 제목
        Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
        if (words.isEmpty()) { // 단어가 없으면
            Text(stringResource(R.string.empty_words), fontSize = spResource(R.dimen.text_body)) // 안내 문구
        } else { // 있으면
            LazyColumn { // 스크롤 목록
                items(words, key = { it.id }) { w -> // 단어마다 카드 하나
                    Card( // 카드 박스
                        modifier = Modifier
                            .fillMaxWidth() // 가로 가득
                            .padding(vertical = dimensionResource(R.dimen.space_xs)) // 위아래 간격
                    ) {
                        Row( // 카드 안 가로 배치
                            modifier = Modifier
                                .fillMaxWidth() // 가로 가득
                                .padding(dimensionResource(R.dimen.space_m)), // 안쪽 여백
                            verticalAlignment = Alignment.CenterVertically // 세로 가운데
                        ) {
                            Column(modifier = Modifier.weight(1f)) { // 글자 영역
                                Text(w.word, fontSize = spResource(R.dimen.text_title), fontWeight = FontWeight.Bold) // 영어
                                Text(w.meaning, fontSize = spResource(R.dimen.text_body)) // 뜻
                            }
                            TextButton( // 수정 버튼
                                onClick = { onEdit(w) }, // 부모에게 알림
                                modifier = Modifier.heightIn(min = dimensionResource(R.dimen.touch_min)) // 터치 영역
                            ) { Text(stringResource(R.string.btn_edit), fontSize = spResource(R.dimen.text_body)) } // 글자
                            TextButton( // 삭제 버튼
                                onClick = { onDelete(w) }, // 부모에게 알림
                                modifier = Modifier.heightIn(min = dimensionResource(R.dimen.touch_min)) // 터치 영역
                            ) { Text(stringResource(R.string.btn_delete), fontSize = spResource(R.dimen.text_body)) } // 글자
                        }
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true, name = "단어 입력 폼")
@Composable
fun WordFormPreview() {
    MaterialTheme {
        WordForm(
            english = "",
            korean = "",
            isEditing = false,
            showError = false,
            onEnglishChange = {},
            onKoreanChange = {},
            onSave = {},
            onCancel = {}
        )
    }
}

@Preview(showBackground = true, name = "단어 입력 폼 - 빈칸 에러")
@Composable
fun WordFormErrorPreview() {
    MaterialTheme {
        WordForm(
            english = "",
            korean = "",
            isEditing = false,
            showError = true, // 에러 문구가 보이는 상태
            onEnglishChange = {},
            onKoreanChange = {},
            onSave = {},
            onCancel = {}
        )
    }
}

@Preview(showBackground = true, name = "단어 목록")
@Composable
fun WordListPreview() {
    MaterialTheme {
        WordList(
            title = "토익 (2개)",
            words = listOf(
                StudyWord(id = 1, category = "토익", word = "Apple", meaning = "사과"),
                StudyWord(id = 2, category = "토익", word = "Banana", meaning = "바나나")
            ),
            onEdit = {},
            onDelete = {}
        )
    }
}
