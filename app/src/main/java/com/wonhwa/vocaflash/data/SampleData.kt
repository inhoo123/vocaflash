package com.wonhwa.vocaflash.data // data 폴더 패키지

val sampleCategories = listOf("토익", "수능") // 프리뷰용 카테고리

val sampleWords = listOf( // 프리뷰용 단어 목록
    StudyWord(1, "토익", "apple", "사과"), // 단어 1
    StudyWord(2, "토익", "banana", "바나나", isKnown = true), // 단어 2 (아는 단어)
    StudyWord(3, "수능", "cherry", "체리") // 단어 3
)
