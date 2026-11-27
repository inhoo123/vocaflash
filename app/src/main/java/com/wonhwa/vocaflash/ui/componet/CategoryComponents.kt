package com.wonhwa.vocaflash.ui.componet // ui 폴더이므로 .ui

import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.foundation.lazy.LazyRow // 가로 스크롤 목록
import androidx.compose.foundation.lazy.items // 목록 반복
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.* // remember, mutableStateOf, Composable
import androidx.compose.ui.Alignment // 정렬
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.unit.dp // dp 단위
import androidx.compose.ui.unit.sp // sp 단위

// 여기에 CategoryAddRow, CategoryChips 함수를 붙여넣기
@Composable // 카테고리 선택 칩 줄
fun CategoryChips(
    categories: List<String>, // 카테고리 이름들
    selected: String?, // 현재 선택된 카테고리 (null=미분류)
    onSelect: (String?) -> Unit // 칩을 눌렀을 때 실행할 함수
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) { // 가로 스크롤, 칩 사이 간격 8dp
        item { // 맨 앞에 고정으로 들어가는 칩 하나
            FilterChip( // 선택 가능한 칩
                selected = selected == null, // 선택값이 null이면 켜짐
                onClick = { onSelect(null) }, // 누르면 미분류 선택
                label = { Text("미분류", fontSize = 16.sp) } // 칩 글자
            )
        }
        items(categories) { c -> // 카테고리마다 칩 하나씩
            FilterChip( // 선택 가능한 칩
                selected = selected == c, // 내 이름과 선택값이 같으면 켜짐
                onClick = { onSelect(c) }, // 누르면 이 카테고리 선택
                label = { Text(c, fontSize = 16.sp) } // 칩 글자
            )
        }
    }
}
// ===================== 4. 부품 함수들 (모듈) =====================

@Composable // 카테고리 추가 줄 (입력칸 + 버튼)
fun CategoryAddRow(onAdd: (String) -> Boolean) { // onAdd: 추가 성공하면 true를 돌려주는 함수
    var name by remember { mutableStateOf("") } // 카테고리 입력 글자 (이 부품 안에서만 쓰는 상태)
    var error by remember { mutableStateOf(false) } // 카테고리 에러 표시 여부

    Column { // 세로 배치
        Row(verticalAlignment = Alignment.CenterVertically) { // 가로 배치, 세로 가운데 정렬
            OutlinedTextField( // 카테고리 입력칸
                value = name, // 현재 입력값
                onValueChange = { name = it; error = false }, // 입력이 바뀌면 저장하고 에러 끄기
                label = { Text("새 카테고리 (예: 토익)") }, // 칸 이름
                singleLine = true, // 한 줄만 입력
                isError = error, // 에러면 빨간색
                modifier = Modifier.weight(1f) // 남는 가로 공간 차지
            )
            Spacer(Modifier.width(8.dp)) // 가로 간격
            Button( // 카테고리 추가 버튼
                onClick = { // 눌렀을 때
                    if (onAdd(name)) { // 부모에게 추가를 요청하고 성공하면
                        name = "" // 입력칸 비우기
                        error = false // 에러 끄기
                    } else { // 실패하면
                        error = true // 에러 표시
                    }
                },
                modifier = Modifier.heightIn(min = 48.dp) // 터치 영역 48dp 이상
            ) {
                Text("추가", fontSize = 16.sp) // 버튼 글자
            }
        }
        if (error) { // 에러일 때만
            Text( // 에러 문구
                text = "카테고리 이름이 비었거나 이미 있어요.", // 안내 문구
                color = MaterialTheme.colorScheme.error, // 빨간색
                fontSize = 14.sp // 글자 크기
            )
        }
    }
}