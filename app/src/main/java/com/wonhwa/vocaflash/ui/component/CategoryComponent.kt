package com.wonhwa.vocaflash.ui.component

import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.foundation.lazy.LazyRow // 가로 스크롤 목록
import androidx.compose.foundation.lazy.items // 목록 반복
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.* // remember, mutableStateOf
import androidx.compose.ui.Alignment // 정렬
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.res.dimensionResource // dimens.xml 읽기
import androidx.compose.ui.res.stringResource // strings.xml 읽기
import androidx.compose.ui.tooling.preview.Preview
import com.wonhwa.vocaflash.R // 리소스 모음 R
import com.wonhwa.vocaflash.ui.component.spResource

@Composable // 카테고리 추가 줄
fun CategoryAddRow(onAdd: (String) -> Boolean) { // 추가 성공하면 true
    var name by remember { mutableStateOf("") } // 카테고리 입력 글자
    var error by remember { mutableStateOf(false) } // 에러 표시 여부

    Column { // 세로 배치
        Row(verticalAlignment = Alignment.CenterVertically) { // 가로 배치
            OutlinedTextField( // 카테고리 입력칸
                value = name, // 현재 값
                onValueChange = { name = it; error = false }, // 입력 반영 + 에러 끄기
                label = { Text(stringResource(R.string.category_new_label)) }, // 칸 이름
                singleLine = true, // 한 줄
                isError = error, // 에러면 빨간색
                modifier = Modifier.weight(1f) // 남는 가로 공간
            )
            Spacer(Modifier.width(dimensionResource(R.dimen.space_s))) // 가로 간격
            Button( // 추가 버튼
                onClick = { // 눌렀을 때
                    if (onAdd(name)) { // 부모에게 요청해서 성공하면
                        name = "" // 입력칸 비우기
                        error = false // 에러 끄기
                    } else { // 실패하면
                        error = true // 에러 표시
                    }
                },
                modifier = Modifier.heightIn(min = dimensionResource(R.dimen.touch_min)) // 터치 영역
            ) {
                Text(stringResource(R.string.btn_add), fontSize = spResource(R.dimen.text_body)) // 버튼 글자
            }
        }
        if (error) { // 에러일 때만
            Text( // 에러 문구
                text = stringResource(R.string.category_error), // 안내 문구
                color = MaterialTheme.colorScheme.error, // 빨간색
                fontSize = spResource(R.dimen.text_small) // 작은 글자
            )
        }
    }
}

@Composable // 카테고리 선택 칩 줄
fun CategoryChips(
    categories: List<String>, // 카테고리 이름들
    selected: String?, // 선택된 카테고리 (null=미분류)
    onSelect: (String?) -> Unit // 칩을 눌렀을 때 실행
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_s))) { // 가로 스크롤
        item { // 맨 앞 고정 칩
            FilterChip( // 선택 가능한 칩
                selected = selected == null, // null이면 켜짐
                onClick = { onSelect(null) }, // 누르면 미분류 선택
                label = { Text(stringResource(R.string.uncategorized), fontSize = spResource(R.dimen.text_body)) } // 글자
            )
        }
        items(categories) { c -> // 카테고리마다 칩 하나
            FilterChip( // 선택 가능한 칩
                selected = selected == c, // 같으면 켜짐
                onClick = { onSelect(c) }, // 누르면 선택
                label = { Text(c, fontSize = spResource(R.dimen.text_body)) } // 카테고리 이름
            )
        }
    }
}

@Preview(showBackground = true, name = "카테고리 추가 줄")
@Composable
fun CategoryAddRowPreview() {
    MaterialTheme {
        CategoryAddRow(onAdd = { true }) // 항상 성공하는 가짜 동작
    }
}

@Preview(showBackground = true, name = "카테고리 칩")
@Composable
fun CategoryChipsPreview() {
    MaterialTheme {
        CategoryChips(
            categories = listOf("토익", "일상", "비즈니스", "여행"),
            selected = "토익", // 토익이 선택된 상태
            onSelect = {}
        )
    }
}
