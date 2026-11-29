package com.wonhwa.vocaflash.ui.screen // screen 폴더 패키지

import androidx.activity.compose.BackHandler // 휴대폰 뒤로가기 처리 도구
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.* // remember, mutableStateOf, mutableStateListOf 등
import androidx.compose.ui.res.stringResource // strings.xml 읽기
import androidx.compose.ui.tooling.preview.Preview
import com.wonhwa.vocaflash.R // 리소스 모음 R
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스

@Composable // Compose 화면 함수
fun VocaScreen() {
    val words = remember { mutableStateListOf<StudyWord>() } // 전체 단어 목록 (메모리 저장)
    val categories = remember { mutableStateListOf<String>() } // 카테고리 이름 목록
    var nextId by remember { mutableStateOf(1) } // 다음에 쓸 고유 번호
    var inputCategory by remember { mutableStateOf<String?>(null) } // 입력용 선택 카테고리
    var viewCategory by remember { mutableStateOf<String?>(null) } // S-02에서 보고 있는 카테고리
    var showRecord by remember { mutableStateOf(false) } // true면 S-02 화면
    var editingWord by remember { mutableStateOf<StudyWord?>(null) } // 수정 중인 단어
    var flashMode by remember { mutableStateOf<Boolean?>(null) } // 플래시카드 모드 (null=안 함)
    var english by remember { mutableStateOf("") } // 영어 입력값
    var korean by remember { mutableStateOf("") } // 뜻 입력값
    var showError by remember { mutableStateOf(false) } // 빈칸 에러 표시 여부
    val uncategorized = stringResource(R.string.uncategorized) // "미분류" 글자 (예약어 검사용)

    BackHandler(enabled = showRecord || editingWord != null || flashMode != null) { // 뒤로가기 가로챔
        if (flashMode != null) { // 플래시카드 중이면
            flashMode = null // 닫고 S-02로
        } else if (editingWord != null) { // 수정 화면이면
            editingWord = null // 닫고 S-02로
        } else { // S-02면
            showRecord = false // S-01로
        }
    }

    val editing = editingWord // 수정 중 단어를 안전하게 복사
    val flash = flashMode // 플래시카드 모드를 안전하게 복사

    if (flash != null) { // 플래시카드 화면
        FlashCardScreen(
            words = words.filter { it.category == viewCategory }, // 보던 카테고리의 단어들
            random = flash, // 랜덤 여부
            onMark = { w, known -> // 안다/모른다 기록
                val index = words.indexOfFirst { it.id == w.id } // 위치 찾기
                if (index != -1) { // 찾았다면
                    words[index] = words[index].copy(isKnown = known) // 안다 여부 저장
                }
            },
            onClose = { flashMode = null } // 닫기 → S-02
        )
    } else if (editing != null) { // 수정 화면
        EditScreen(
            word = editing, // 수정할 단어
            categories = categories, // 카테고리 목록
            onSave = { updated -> // 저장 시
                val index = words.indexOfFirst { it.id == updated.id } // 위치 찾기
                if (index != -1) { // 찾았다면
                    words[index] = updated // 수정본으로 교체
                }
                editingWord = null // 수정 화면 닫기
            },
            onBack = { editingWord = null } // 취소하면 S-02로
        )
    } else if (showRecord) { // S-02 단어 기록 화면
        RecordScreen(
            category = viewCategory, // 보고 있는 카테고리
            words = words.filter { it.category == viewCategory }, // 그 카테고리 단어만
            onBack = { showRecord = false }, // 뒤로 → S-01
            onEdit = { w -> editingWord = w }, // 수정 버튼 → 수정 화면
            onDelete = { w -> words.remove(w) }, // 삭제 확정 → 제거
            onStartFlash = { random -> flashMode = random } // 플래시카드 시작
        )
    } else { // S-01 단어 입력 화면
        InputScreen(
            categories = categories, // 카테고리 목록
            words = words, // 개수 표시용
            inputCategory = inputCategory, // 입력용 선택 카테고리
            english = english, // 영어 입력값
            korean = korean, // 뜻 입력값
            isEditing = false, // 입력 화면은 추가 전용
            showError = showError, // 에러 표시 여부
            onAddCategory = { name -> // 카테고리 추가 요청
                val trimmed = name.trim() // 공백 제거
                if (trimmed.isEmpty() || categories.contains(trimmed) || trimmed == uncategorized) { // 빈칸/중복/예약어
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
                    words.add(StudyWord(nextId, inputCategory, english.trim(), korean.trim())) // 추가
                    nextId++ // 다음 번호
                    english = "" // 입력칸 비우기
                    korean = "" // 입력칸 비우기
                    showError = false // 에러 끄기
                }
            },
            onCancel = { }, // 수정 모드가 없으니 할 일 없음
            onOpenCategory = { c -> // 카테고리 카드 클릭
                viewCategory = c // 볼 카테고리 저장
                showRecord = true // S-02로 이동
            }
        )
    }
}
@Preview(showBackground = true, name = "전체 앱 (VocaScreen)")
@Composable
fun VocaScreenPreview() {
    MaterialTheme {
        VocaScreen() // 상태를 직접 들고 있어서 값을 넘길 필요가 없음
    }
}
