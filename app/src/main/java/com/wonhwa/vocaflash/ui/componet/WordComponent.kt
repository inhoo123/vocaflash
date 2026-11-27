package com.wonhwa.vocaflash.ui.componet // ui 폴더 패키지

import androidx.compose.foundation.layout.* // Column, Row, Spacer, padding 등 배치 도구
import androidx.compose.foundation.lazy.LazyColumn // 세로 스크롤 목록
import androidx.compose.foundation.lazy.items // 목록 항목 반복 함수
import androidx.compose.material3.* // Material3 UI 부품들
import androidx.compose.runtime.Composable // Composable 표시
import androidx.compose.ui.Alignment // 정렬 옵션
import androidx.compose.ui.Modifier // 크기, 여백 등을 꾸미는 도구
import androidx.compose.ui.text.font.FontWeight // 글자 굵기
import androidx.compose.ui.unit.dp // 크기 단위 dp
import androidx.compose.ui.unit.sp // 글자 크기 단위 sp
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스

@Composable // 단어/뜻 입력 폼
fun WordForm(
    english: String, // 영어 입력값
    korean: String, // 뜻 입력값
    isEditing: Boolean, // 수정 모드 여부
    showError: Boolean, // 에러 표시 여부
    onEnglishChange: (String) -> Unit, // 영어가 바뀔 때 실행
    onKoreanChange: (String) -> Unit, // 뜻이 바뀔 때 실행
    onSave: () -> Unit, // 저장 버튼 눌렀을 때 실행
    onCancel: () -> Unit // 취소 버튼 눌렀을 때 실행
) {
    Column { // 세로 배치
        Text( // 현재 모드 안내
            text = if (isEditing) "단어 수정 중" else "새 단어 추가", // 모드별 글자
            fontSize = 18.sp, // 글자 크기
            fontWeight = FontWeight.Bold // 굵게
        )
        Spacer(Modifier.height(8.dp)) // 세로 간격
        OutlinedTextField( // 영어 입력칸
            value = english, // 현재 값
            onValueChange = onEnglishChange, // 바뀌면 부모에게 알림
            label = { Text("영어 단어") }, // 칸 이름
            singleLine = true, // 한 줄만
            isError = showError && english.isBlank(), // 비었으면 빨간색
            modifier = Modifier.fillMaxWidth() // 가로 가득
        )
        if (showError && english.isBlank()) { // 영어가 비었을 때만
            Text("단어를 입력해 주세요", color = MaterialTheme.colorScheme.error, fontSize = 14.sp) // 안내 문구
        }
        Spacer(Modifier.height(8.dp)) // 세로 간격
        OutlinedTextField( // 뜻 입력칸
            value = korean, // 현재 값
            onValueChange = onKoreanChange, // 바뀌면 부모에게 알림
            label = { Text("한국어 뜻") }, // 칸 이름
            singleLine = true, // 한 줄만
            isError = showError && korean.isBlank(), // 비었으면 빨간색
            modifier = Modifier.fillMaxWidth() // 가로 가득
        )
        if (showError && korean.isBlank()) { // 뜻이 비었을 때만
            Text("뜻을 입력해 주세요", color = MaterialTheme.colorScheme.error, fontSize = 14.sp) // 안내 문구
        }
        Spacer(Modifier.height(8.dp)) // 세로 간격
        Row { // 버튼 가로 배치
            Button(onClick = onSave, modifier = Modifier.heightIn(min = 48.dp)) { // 저장 버튼 (48dp 이상)
                Text(if (isEditing) "수정 저장" else "저장", fontSize = 16.sp) // 모드별 글자
            }
            if (isEditing) { // 수정 중일 때만
                Spacer(Modifier.width(8.dp)) // 가로 간격
                OutlinedButton(onClick = onCancel, modifier = Modifier.heightIn(min = 48.dp)) { // 취소 버튼
                    Text("취소", fontSize = 16.sp) // 버튼 글자
                }
            }
        }
    }
}

@Composable // 단어 목록
fun WordList(
    title: String, // 목록 제목
    words: List<StudyWord>, // 보여줄 단어들
    onEdit: (StudyWord) -> Unit, // 수정 버튼 눌렀을 때 실행
    onDelete: (StudyWord) -> Unit, // 삭제 버튼 눌렀을 때 실행
    modifier: Modifier = Modifier // 바깥에서 크기를 정할 수 있게 받음
) {
    Column(modifier = modifier) { // 세로 배치
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold) // 제목
        Spacer(Modifier.height(8.dp)) // 세로 간격
        if (words.isEmpty()) { // 단어가 없으면
            Text("등록된 단어가 없습니다", fontSize = 16.sp) // 안내 문구
        } else { // 있으면
            LazyColumn { // 스크롤 목록
                items(words, key = { it.id }) { w -> // 단어마다 카드 하나
                    Card( // 카드 박스
                        modifier = Modifier
                            .fillMaxWidth() // 가로 가득
                            .padding(vertical = 4.dp) // 카드 위아래 간격
                    ) {
                        Row( // 카드 안 가로 배치
                            modifier = Modifier
                                .fillMaxWidth() // 가로 가득
                                .padding(12.dp), // 안쪽 여백
                            verticalAlignment = Alignment.CenterVertically // 세로 가운데
                        ) {
                            Column(modifier = Modifier.weight(1f)) { // 글자 영역
                                Text(w.word, fontSize = 18.sp, fontWeight = FontWeight.Bold) // 영어
                                Text(w.meaning, fontSize = 16.sp) // 뜻
                            }
                            TextButton( // 수정 버튼
                                onClick = { onEdit(w) }, // 누르면 부모에게 알림
                                modifier = Modifier.heightIn(min = 48.dp) // 터치 영역
                            ) { Text("수정", fontSize = 16.sp) } // 버튼 글자
                            TextButton( // 삭제 버튼
                                onClick = { onDelete(w) }, // 누르면 부모에게 알림
                                modifier = Modifier.heightIn(min = 48.dp) // 터치 영역
                            ) { Text("삭제", fontSize = 16.sp) } // 버튼 글자
                        }
                    }
                }
            }
        }
    }
}
