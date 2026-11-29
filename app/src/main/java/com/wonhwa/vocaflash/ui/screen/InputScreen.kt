package com.wonhwa.vocaflash.ui.screen // screen 폴더 패키지

import androidx.compose.foundation.clickable // 클릭 가능하게
import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.foundation.rememberScrollState // 스크롤 위치 기억
import androidx.compose.foundation.verticalScroll // 세로 스크롤
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.Composable // Composable 표시
import androidx.compose.ui.Alignment // 정렬
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.res.dimensionResource // dimens.xml 읽기
import androidx.compose.ui.res.stringResource // strings.xml 읽기
import androidx.compose.ui.text.font.FontWeight // 글자 굵기
import androidx.compose.ui.tooling.preview.Preview
import com.wonhwa.vocaflash.R // 리소스 모음 R
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.component.CategoryAddRow // 카테고리 추가 줄
import com.wonhwa.vocaflash.ui.component.CategoryChips // 카테고리 칩
import com.wonhwa.vocaflash.ui.component.WordForm // 단어 입력 폼
import com.wonhwa.vocaflash.ui.component.spResource // sp 도우미

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // S-01 단어 입력 화면
fun InputScreen(
    categories: List<String>, // 카테고리 목록
    words: List<StudyWord>, // 전체 단어 (개수 계산용)
    inputCategory: String?, // 입력용 선택 카테고리
    english: String, // 영어 입력값
    korean: String, // 뜻 입력값
    isEditing: Boolean, // 수정 모드 여부
    showError: Boolean, // 에러 표시 여부
    onAddCategory: (String) -> Boolean, // 카테고리 추가 요청
    onSelectCategory: (String?) -> Unit, // 카테고리 선택
    onEnglishChange: (String) -> Unit, // 영어 변경
    onKoreanChange: (String) -> Unit, // 뜻 변경
    onSave: () -> Unit, // 저장
    onCancel: () -> Unit, // 취소
    onOpenCategory: (String?) -> Unit // 카테고리 카드 클릭
) {
    Scaffold( // 기본 화면 틀
        modifier = Modifier.fillMaxSize(), // 전체 크기
        topBar = { TopAppBar(title = { Text(stringResource(R.string.top_title)) }) } // 상단 제목줄
    ) { innerPadding -> // 상단바 여백
        Column( // 세로 배치
            modifier = Modifier
                .fillMaxSize() // 화면 가득
                .padding(innerPadding) // 상단바 여백
                .imePadding() // 키보드에 안 가려지게
                .verticalScroll(rememberScrollState()) // 스크롤
                .padding(dimensionResource(R.dimen.space_l)) // 가장자리 여백
        ) {
            CategoryAddRow(onAdd = onAddCategory) // 카테고리 추가 줄
            Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격

            Text(stringResource(R.string.select_category), fontSize = spResource(R.dimen.text_body)) // 안내 글자
            CategoryChips( // 입력용 칩
                categories = categories, // 목록
                selected = inputCategory, // 선택값
                onSelect = onSelectCategory // 선택 시 실행
            )
            HorizontalDivider(Modifier.padding(vertical = dimensionResource(R.dimen.space_s))) // 구분선

            WordForm( // 단어/뜻 입력 폼
                english = english,
                korean = korean,
                isEditing = isEditing,
                showError = showError,
                onEnglishChange = onEnglishChange,
                onKoreanChange = onKoreanChange,
                onSave = onSave,
                onCancel = onCancel
            )
            HorizontalDivider(Modifier.padding(vertical = dimensionResource(R.dimen.space_s))) // 구분선

            Text(stringResource(R.string.category_list_title), fontSize = spResource(R.dimen.text_title), fontWeight = FontWeight.Bold) // 제목
            Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
            CategoryRow(stringResource(R.string.uncategorized), words.count { it.category == null }) { onOpenCategory(null) } // 미분류 카드
            categories.forEach { c -> // 카테고리마다 카드
                CategoryRow(c, words.count { it.category == c }) { onOpenCategory(c) } // 카드 + 클릭
            }
        }
    }
}

@Composable // 카테고리 카드 한 줄
fun CategoryRow(name: String, count: Int, onClick: () -> Unit) {
    Card( // 카드 박스
        modifier = Modifier
            .fillMaxWidth() // 가로 가득
            .padding(vertical = dimensionResource(R.dimen.space_xs)) // 위아래 간격
            .clickable(onClick = onClick) // 누르면 실행
    ) {
        Row( // 카드 안 가로 배치
            modifier = Modifier
                .fillMaxWidth() // 가로 가득
                .heightIn(min = dimensionResource(R.dimen.touch_min)) // 터치 영역
                .padding(dimensionResource(R.dimen.space_m)), // 안쪽 여백
            verticalAlignment = Alignment.CenterVertically, // 세로 가운데
            horizontalArrangement = Arrangement.SpaceBetween // 양끝 정렬
        ) {
            Text(name, fontSize = spResource(R.dimen.text_title), fontWeight = FontWeight.Bold) // 이름
            Text(stringResource(R.string.word_count_arrow, count), fontSize = spResource(R.dimen.text_body)) // 개수
        }
    }
}

@Preview(showBackground = true, name = "S-01 단어 입력 화면")
@Composable
fun InputScreenPreview() {
    MaterialTheme {
        InputScreen(
            categories = listOf("토익", "일상"),
            words = listOf(
                StudyWord(id = 1, category = "토익", word = "Apple", meaning = "사과"),
                StudyWord(id = 2, category = "일상", word = "Water", meaning = "물")
            ),
            inputCategory = "토익",
            english = "",
            korean = "",
            isEditing = false,
            showError = false,
            onAddCategory = { true },
            onSelectCategory = {},
            onEnglishChange = {},
            onKoreanChange = {},
            onSave = {},
            onCancel = {},
            onOpenCategory = {}
        )
    }
}

