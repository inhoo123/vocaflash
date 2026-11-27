package com.wonhwa.vocaflash.data // data 폴더 패키지

data class StudyWord( // 단어 하나를 표현하는 데이터 클래스
    val id: Int, // 각 단어를 구분하는 고유 번호
    val category: String?, // 소속 카테고리 (null이면 미분류)
    val word: String, // 영어 단어
    val meaning: String, // 한국어 뜻
    val isKnown: Boolean = false // 플래시카드 "안다" 체크 여부 (4단계에서 사용)
)
