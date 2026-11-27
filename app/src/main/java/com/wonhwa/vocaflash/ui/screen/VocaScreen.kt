package com.wonhwa.vocaflash.ui.screen // ui 폴더 패키지

import androidx.activity.compose.BackHandler // 휴대폰 뒤로가기 버튼을 처리하는 도구
import androidx.compose.runtime.* // remember, mutableStateOf, mutableStateListOf 등
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스

@Composable // Compose 화면 함수
fun VocaScreen() {
    val words = remember { mutableStateListOf<StudyWord>() } // 전체 단어 목록 (메모리 저장)
    val categories = remember { mutableStateListOf<String>() } // 카테고리 이름 목록
    var nextId by remember { mutableStateOf(1) } // 다음에 쓸 고유 번호
    var inputCategory by remember { mutableStateOf<String?>(null) } // 입력할 때 선택한 카테고리 (null=미분류)
    var viewCategory by remember { mutableStateOf<String?>(null) } // S-02에서 보고 있는 카테고리
    var showRecord by remember { mutableStateOf(false) } // true면 S-02, false면 S-01 화면
    var english by remember { mutableStateOf("") } // 영어 입력값
    var korean by remember { mutableStateOf("") } // 뜻 입력값
    var editingId by remember { mutableStateOf<Int?>(null) } // 수정 중인 단어 id (null이면 추가 모드)
    var showError by remember { mutableStateOf(false) } // 빈칸 에러 표시 여부

    BackHandler(enabled = showRecord) { // S-02에 있을 때만 휴대폰 뒤로가기를 가로챔
        showRecord = false // S-01로 돌아가기
    }

    if (showRecord) { // S-02 단어 기록 화면
        RecordScreen(
            category = viewCategory, // 보고 있는 카테고리
            words = words.filter { it.category == viewCategory }, // 그 카테고리 단어만 골라서 전달
            onBack = { showRecord = false }, // 뒤로 버튼 → S-01
            onEdit = { w -> // 수정 버튼
                editingId = w.id // 수정 대상 저장
                inputCategory = w.category // 입력 화면의 카테고리도 맞춤
                english = w.word // 기존 영어 채우기
                korean = w.meaning // 기존 뜻 채우기
                showError = false // 에러 끄기
                showRecord = false // 입력 화면(S-01)으로 이동해서 수정
            },
            onDelete = { w -> // 삭제 버튼
                words.remove(w) // 목록에서 삭제
                if (editingId == w.id) { // 수정 중이던 단어였다면
                    editingId = null // 수정 모드 해제
                    english = "" // 입력칸 비우기
                    korean = "" // 입력칸 비우기
                }
            }
        )
    } else { // S-01 단어 입력 화면
        InputScreen(
            categories = categories, // 카테고리 목록
            words = words, // 개수 표시용 전체 단어
            inputCategory = inputCategory, // 현재 선택된 입력용 카테고리
            english = english, // 영어 입력값
            korean = korean, // 뜻 입력값
            isEditing = editingId != null, // 수정 모드 여부
            showError = showError, // 에러 표시 여부
            onAddCategory = { name -> // 카테고리 추가 요청
                val trimmed = name.trim() // 앞뒤 공백 제거
                if (trimmed.isEmpty() || categories.contains(trimmed) || trimmed == "미분류") { // 빈칸/중복/예약어
                    false // 실패
                } else { // 정상
                    categories.add(trimmed) // 추가
                    inputCategory = trimmed // 방금 만든 카테고리 선택
                    true // 성공
                }
            },
            onSelectCategory = { inputCategory = it }, // 칩 선택
            onEnglishChange = { english = it }, // 영어 입력 변경
            onKoreanChange = { korean = it }, // 뜻 입력 변경
            onSave = { // 저장 버튼
                if (english.isBlank() || korean.isBlank()) { // 빈칸이면
                    showError = true // 에러 표시 (저장 안 함)
                } else { // 정상이면
                    val currentId = editingId // 수정 중인 id 복사
                    if (currentId == null) { // 추가 모드
                        words.add(
                            StudyWord(
                                nextId,
                                inputCategory,
                                english.trim(),
                                korean.trim()
                            )
                        ) // 추가
                        nextId++ // 다음 번호
                    } else { // 수정 모드
                        val index = words.indexOfFirst { it.id == currentId } // 위치 찾기
                        if (index != -1) { // 찾았다면
                            words[index] = words[index].copy( // 일부만 교체
                                category = inputCategory, // 카테고리
                                word = english.trim(), // 단어
                                meaning = korean.trim() // 뜻
                            )
                        }
                        editingId = null // 수정 모드 종료
                    }
                    english = "" // 입력칸 비우기
                    korean = "" // 입력칸 비우기
                    showError = false // 에러 끄기
                }
            },
            onCancel = { // 취소 버튼
                editingId = null // 수정 모드 종료
                english = "" // 입력칸 비우기
                korean = "" // 입력칸 비우기
                showError = false // 에러 끄기
            },
            onOpenCategory = { c -> // 카테고리 카드 클릭
                viewCategory = c // 볼 카테고리 저장
                showRecord = true // S-02로 이동
            }
        )
    }
}
