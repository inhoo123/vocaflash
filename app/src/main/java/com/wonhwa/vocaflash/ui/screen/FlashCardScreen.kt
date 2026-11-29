package com.wonhwa.vocaflash.ui.screen // screen 폴더 패키지

import androidx.compose.foundation.clickable // 클릭 가능하게
import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.* // remember, mutableStateOf
import androidx.compose.ui.Alignment // 정렬
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.res.dimensionResource // dimens.xml 읽기
import androidx.compose.ui.res.stringResource // strings.xml 읽기
import androidx.compose.ui.text.font.FontWeight // 글자 굵기
import androidx.compose.ui.text.style.TextAlign // 가운데 정렬
import androidx.compose.ui.tooling.preview.Preview
import com.wonhwa.vocaflash.R // 리소스 모음 R
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스
import com.wonhwa.vocaflash.ui.component.spResource // sp 도우미

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // 플래시카드 화면 (S-03a)
fun FlashCardScreen(
    words: List<StudyWord>, // 학습할 단어들
    random: Boolean, // true면 랜덤
    onMark: (StudyWord, Boolean) -> Unit, // 안다/모른다 기록
    onClose: () -> Unit // S-02로 돌아가기
) {
    val deck = remember { if (random) words.shuffled() else words.toList() } // 처음 한 번만 순서 결정
    var index by remember { mutableStateOf(0) } // 현재 카드 번호
    var flipped by remember { mutableStateOf(false) } // true면 뜻 보임
    var knownCount by remember { mutableStateOf(0) } // 안다 개수
    var unknownCount by remember { mutableStateOf(0) } // 모른다 개수
    var ended by remember { mutableStateOf(false) } // 종료 버튼 눌렀는지
    val finished = ended || index >= deck.size // 끝났는지

    Scaffold( // 기본 화면 틀
        modifier = Modifier.fillMaxSize(), // 전체 크기
        topBar = { // 상단바
            TopAppBar(
                title = { // 제목
                    Text(
                        if (finished) stringResource(R.string.flash_result_title) // 끝났으면 결과
                        else stringResource(R.string.flash_progress, index + 1, deck.size) // 아니면 진행 표시
                    )
                },
                navigationIcon = { // 왼쪽 버튼
                    TextButton(onClick = { if (finished) onClose() else ended = true }) { // 끝났으면 닫기, 아니면 종료
                        Text(
                            stringResource(if (finished) R.string.btn_to_list_arrow else R.string.btn_end), // 버튼 글자
                            fontSize = spResource(R.dimen.text_body)
                        )
                    }
                }
            )
        }
    ) { innerPadding -> // 상단바 여백
        Column( // 세로 배치
            modifier = Modifier
                .fillMaxSize() // 가득
                .padding(innerPadding) // 상단바 여백
                .padding(dimensionResource(R.dimen.space_l)), // 가장자리 여백
            horizontalAlignment = Alignment.CenterHorizontally // 가로 가운데
        ) {
            if (finished) { // ----- 결과 화면 -----
                Spacer(Modifier.height(dimensionResource(R.dimen.space_huge))) // 위쪽 간격
                Text(stringResource(R.string.flash_result_title), fontSize = spResource(R.dimen.text_result_title), fontWeight = FontWeight.Bold) // 제목
                Spacer(Modifier.height(dimensionResource(R.dimen.space_xl))) // 간격
                Text(stringResource(R.string.known_count, knownCount), fontSize = spResource(R.dimen.text_result)) // 안 단어 수
                Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
                Text(stringResource(R.string.unknown_count, unknownCount), fontSize = spResource(R.dimen.text_result)) // 모르는 단어 수
                Spacer(Modifier.height(dimensionResource(R.dimen.space_xxl))) // 간격
                Button(onClick = onClose, modifier = Modifier.heightIn(min = dimensionResource(R.dimen.touch_min))) { // 목록으로
                    Text(stringResource(R.string.btn_to_list), fontSize = spResource(R.dimen.text_body)) // 글자
                }
            } else { // ----- 카드 화면 -----
                val card = deck[index] // 현재 카드
                Card( // 큰 카드
                    modifier = Modifier
                        .fillMaxWidth() // 가로 가득
                        .weight(1f) // 남는 세로 공간
                        .clickable { flipped = !flipped } // 누르면 뒤집기
                ) {
                    Box( // 내용을 가운데 배치
                        modifier = Modifier.fillMaxSize().padding(dimensionResource(R.dimen.space_xl)), // 가득 + 여백
                        contentAlignment = Alignment.Center // 가운데
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) { // 세로 배치
                            if (card.isKnown) { // 예전에 안다고 한 단어면
                                Text(stringResource(R.string.known_badge), fontSize = spResource(R.dimen.text_body)) // 표시
                                Spacer(Modifier.height(dimensionResource(R.dimen.space_s))) // 간격
                            }
                            Text( // 카드 본문
                                text = if (flipped) card.meaning else card.word, // 뜻/단어
                                fontSize = spResource(R.dimen.text_card), // 큰 글자
                                fontWeight = FontWeight.Bold, // 굵게
                                textAlign = TextAlign.Center // 가운데 정렬
                            )
                            Spacer(Modifier.height(dimensionResource(R.dimen.space_l))) // 간격
                            Text( // 안내 문구
                                text = stringResource(if (flipped) R.string.hint_show_word else R.string.hint_show_meaning), // 상태별 안내
                                fontSize = spResource(R.dimen.text_body) // 글자 크기
                            )
                        }
                    }
                }
                Spacer(Modifier.height(dimensionResource(R.dimen.space_l))) // 카드와 버튼 사이
                Row(modifier = Modifier.fillMaxWidth()) { // 버튼 두 개
                    OutlinedButton( // 모른다 버튼
                        onClick = { // 눌렀을 때
                            onMark(card, false) // 모른다 기록
                            unknownCount++ // 개수 +1
                            flipped = false // 다음 카드는 앞면부터
                            index++ // 다음 카드
                        },
                        modifier = Modifier.weight(1f).heightIn(min = dimensionResource(R.dimen.touch_large)) // 절반 너비
                    ) { Text(stringResource(R.string.btn_unknown), fontSize = spResource(R.dimen.text_title)) } // 글자
                    Spacer(Modifier.width(dimensionResource(R.dimen.space_m))) // 버튼 사이 간격
                    Button( // 안다 버튼
                        onClick = { // 눌렀을 때
                            onMark(card, true) // 안다 기록
                            knownCount++ // 개수 +1
                            flipped = false // 다음 카드는 앞면부터
                            index++ // 다음 카드
                        },
                        modifier = Modifier.weight(1f).heightIn(min = dimensionResource(R.dimen.touch_large)) // 절반 너비
                    ) { Text(stringResource(R.string.btn_known), fontSize = spResource(R.dimen.text_title)) } // 글자
                }
            }
        }
    }
}
@Preview(showBackground = true, name = "플래시카드 화면")
@Composable
fun FlashCardScreenPreview() {
    MaterialTheme {
        FlashCardScreen(
            words = listOf(
                StudyWord(id = 1, category = "토익", word = "Apple", meaning = "사과"),
                StudyWord(id = 2, category = "토익", word = "Banana", meaning = "바나나", isKnown = true)
            ),
            random = false,
            onMark = { _, _ -> },
            onClose = {}
        )
    }
}
