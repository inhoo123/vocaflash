package com.wonhwa.vocaflash.ui.screen // screen 폴더 패키지

import androidx.compose.foundation.clickable // 클릭 가능하게 만드는 도구
import androidx.compose.foundation.layout.* // 배치 도구
import androidx.compose.material3.* // Material3 부품
import androidx.compose.runtime.* // remember, mutableStateOf
import androidx.compose.ui.Alignment // 정렬
import androidx.compose.ui.Modifier // 꾸미기 도구
import androidx.compose.ui.text.font.FontWeight // 글자 굵기
import androidx.compose.ui.text.style.TextAlign // 글자 가운데 정렬
import androidx.compose.ui.unit.dp // dp 단위
import androidx.compose.ui.unit.sp // sp 단위
import com.wonhwa.vocaflash.data.StudyWord // 단어 데이터 클래스

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar 실험용 API 표시
@Composable // 플래시카드 화면 (S-03a)
fun FlashCardScreen(
    words: List<StudyWord>, // 학습할 단어들 (선택한 카테고리)
    random: Boolean, // true면 랜덤 순서, false면 순서대로
    onMark: (StudyWord, Boolean) -> Unit, // 안다/모른다 결과를 부모에게 알림
    onClose: () -> Unit // 목록(S-02)으로 돌아가기
) {
    val deck = remember { if (random) words.shuffled() else words.toList() } // 처음 한 번만 카드 순서를 정함
    var index by remember { mutableStateOf(0) } // 지금 몇 번째 카드인지
    var flipped by remember { mutableStateOf(false) } // true면 뜻이 보이는 상태
    var knownCount by remember { mutableStateOf(0) } // "안다" 누른 개수
    var unknownCount by remember { mutableStateOf(0) } // "모른다" 누른 개수
    var ended by remember { mutableStateOf(false) } // 종료 버튼을 눌렀는지
    val finished = ended || index >= deck.size // 끝났는지 (종료했거나 카드를 다 넘김)

    Scaffold( // 기본 화면 틀
        modifier = Modifier.fillMaxSize(), // 전체 크기
        topBar = { // 상단바
            TopAppBar(
                title = { Text(if (finished) "학습 결과" else "카드 ${index + 1} / ${deck.size}") }, // 진행 표시
                navigationIcon = { // 왼쪽 버튼
                    TextButton(onClick = { if (finished) onClose() else ended = true }) { // 끝났으면 닫기, 아니면 종료
                        Text(if (finished) "← 목록" else "종료", fontSize = 16.sp) // 버튼 글자
                    }
                }
            )
        }
    ) { innerPadding -> // 상단바 여백
        Column( // 세로 배치
            modifier = Modifier
                .fillMaxSize() // 가득
                .padding(innerPadding) // 상단바 여백
                .padding(16.dp), // 가장자리 여백
            horizontalAlignment = Alignment.CenterHorizontally // 가로 가운데
        ) {
            if (finished) { // ----- 결과 화면 -----
                Spacer(Modifier.height(48.dp)) // 위쪽 간격
                Text("학습 결과", fontSize = 28.sp, fontWeight = FontWeight.Bold) // 제목
                Spacer(Modifier.height(24.dp)) // 간격
                Text("아는 단어: ${knownCount}개", fontSize = 20.sp) // 안 단어 수
                Spacer(Modifier.height(8.dp)) // 간격
                Text("모르는 단어: ${unknownCount}개", fontSize = 20.sp) // 모르는 단어 수
                Spacer(Modifier.height(32.dp)) // 간격
                Button(onClick = onClose, modifier = Modifier.heightIn(min = 48.dp)) { // 목록으로 버튼
                    Text("목록으로", fontSize = 16.sp) // 버튼 글자
                }
            } else { // ----- 카드 화면 -----
                val card = deck[index] // 현재 카드
                Card( // 큰 카드
                    modifier = Modifier
                        .fillMaxWidth() // 가로 가득
                        .weight(1f) // 남는 세로 공간 차지
                        .clickable { flipped = !flipped } // 누르면 앞/뒤 뒤집기
                ) {
                    Box( // 카드 안 내용을 가운데 배치
                        modifier = Modifier.fillMaxSize().padding(24.dp), // 가득 + 안쪽 여백
                        contentAlignment = Alignment.Center // 가운데 정렬
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) { // 세로 배치
                            if (card.isKnown) { // 예전에 안다고 체크한 단어면
                                Text("✓ 아는 단어", fontSize = 16.sp) // 체크 표시
                                Spacer(Modifier.height(8.dp)) // 간격
                            }
                            Text( // 카드 본문
                                text = if (flipped) card.meaning else card.word, // 뒤집힘 여부에 따라 뜻/단어
                                fontSize = 32.sp, // 큰 글자
                                fontWeight = FontWeight.Bold, // 굵게
                                textAlign = TextAlign.Center // 가운데 정렬
                            )
                            Spacer(Modifier.height(16.dp)) // 간격
                            Text( // 안내 문구
                                text = if (flipped) "(눌러서 단어 보기)" else "(눌러서 뜻 보기)", // 상태별 안내
                                fontSize = 16.sp // 글자 크기
                            )
                        }
                    }
                }
                Spacer(Modifier.height(16.dp)) // 카드와 버튼 사이 간격
                Row(modifier = Modifier.fillMaxWidth()) { // 버튼 두 개 가로 배치
                    OutlinedButton( // 모른다 버튼
                        onClick = { // 눌렀을 때
                            onMark(card, false) // 모른다고 기록
                            unknownCount++ // 모른다 개수 +1
                            flipped = false // 다음 카드는 앞면부터
                            index++ // 다음 카드로
                        },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp) // 절반 너비, 높이 56dp 이상
                    ) { Text("모른다 ✗", fontSize = 18.sp) } // 버튼 글자
                    Spacer(Modifier.width(12.dp)) // 버튼 사이 간격
                    Button( // 안다 버튼
                        onClick = { // 눌렀을 때
                            onMark(card, true) // 안다고 기록
                            knownCount++ // 안다 개수 +1
                            flipped = false // 다음 카드는 앞면부터
                            index++ // 다음 카드로
                        },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp) // 절반 너비, 높이 56dp 이상
                    ) { Text("안다 ✓", fontSize = 18.sp) } // 버튼 글자
                }
            }
        }
    }
}
