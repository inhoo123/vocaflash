package com.wonhwa.vocaflash.ui.screen // ui 폴더 패키지

import androidx.compose.foundation.clickable // 클릭 가능하게 만드는 도구
import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.foundation.rememberScrollState // 스크롤 위치 기억
import androidx.compose.foundation.verticalScroll // 세로 스크롤
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.Composable // Composable 표시
import androidx.compose.ui.Alignment // 정렬
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.text.font.FontWeight // 글자 굵기
import androidx.compose.ui.unit.dp // dp 단위
import androidx.compose.ui.unit.sp // sp 단위
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.componet.CategoryAddRow
import com.wonhwa.vocaflash.ui.componet.CategoryChips
import com.wonhwa.vocaflash.ui.componet.WordForm

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // S-01 단어 입력 화면
fun InputScreen(
    categories: List<String>, // 카테고리 목록
    words: List<StudyWord>, // 전체 단어 (개수 계산용)
    inputCategory: String?, // 입력용으로 선택된 카테고리
    english: String, // 영어 입력값
    korean: String, // 뜻 입력값
    isEditing: Boolean, // 수정 모드 여부
    showError: Boolean, // 에러 표시 여부
    onAddCategory: (String) -> Boolean, // 카테고리 추가 요청 (성공하면 true)
    onSelectCategory: (String?) -> Unit, // 입력용 카테고리 선택
    onEnglishChange: (String) -> Unit, // 영어 변경
    onKoreanChange: (String) -> Unit, // 뜻 변경
    onSave: () -> Unit, // 저장
    onCancel: () -> Unit, // 수정 취소
    onOpenCategory: (String?) -> Unit // 카테고리 카드 클릭 (S-02로 이동)
) {
    Scaffold( // 기본 화면 틀
        modifier = Modifier.fillMaxSize(), // 전체 크기
        topBar = { TopAppBar(title = { Text("VocaFlash 단어장") }) } // 상단 제목줄
    ) { innerPadding -> // 상단바 여백
        Column( // 세로 배치
            modifier = Modifier
                .fillMaxSize() // 화면 가득
                .padding(innerPadding) // 상단바 여백
                .imePadding() // 키보드가 올라와도 입력창이 안 가려짐
                .verticalScroll(rememberScrollState()) // 내용이 길면 스크롤
                .padding(16.dp) // 가장자리 여백
        ) {
            CategoryAddRow(onAdd = onAddCategory) // 카테고리 추가 줄
            Spacer(Modifier.height(8.dp)) // 간격

            Text("저장할 카테고리 선택", fontSize = 16.sp) // 안내 글자
            CategoryChips( // 입력용 카테고리 칩
                categories = categories, // 카테고리 목록
                selected = inputCategory, // 선택값
                onSelect = onSelectCategory // 선택 시 실행
            )
            HorizontalDivider(Modifier.padding(vertical = 8.dp)) // 구분선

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
            HorizontalDivider(Modifier.padding(vertical = 8.dp)) // 구분선

            Text("카테고리 목록 (눌러서 단어 보기)", fontSize = 18.sp, fontWeight = FontWeight.Bold) // 제목
            Spacer(Modifier.height(8.dp)) // 간격
            CategoryRow("미분류", words.count { it.category == null }) { onOpenCategory(null) } // 미분류 카드
            categories.forEach { c -> // 카테고리마다 카드 하나씩
                CategoryRow(c, words.count { it.category == c }) { onOpenCategory(c) } // 카드 + 클릭 동작
            }
        }
    }
}

@Composable // 카테고리 카드 한 줄
fun CategoryRow(name: String, count: Int, onClick: () -> Unit) {
    Card( // 카드 박스
        modifier = Modifier
            .fillMaxWidth() // 가로 가득
            .padding(vertical = 4.dp) // 위아래 간격
            .clickable(onClick = onClick) // 카드를 누르면 실행
    ) {
        Row( // 카드 안 가로 배치
            modifier = Modifier
                .fillMaxWidth() // 가로 가득
                .heightIn(min = 48.dp) // 터치 영역 48dp 이상
                .padding(12.dp), // 안쪽 여백
            verticalAlignment = Alignment.CenterVertically, // 세로 가운데
            horizontalArrangement = Arrangement.SpaceBetween // 양끝 정렬
        ) {
            Text(name, fontSize = 18.sp, fontWeight = FontWeight.Bold) // 카테고리 이름
            Text("${count}개 >", fontSize = 16.sp) // 단어 개수
        }
    }
}
