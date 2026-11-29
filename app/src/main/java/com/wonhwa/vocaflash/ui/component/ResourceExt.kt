package com.wonhwa.vocaflash.ui.component

import androidx.annotation.DimenRes // dimen 리소스 id 표시
import androidx.compose.runtime.Composable // Composable 표시
import androidx.compose.ui.platform.LocalDensity // 화면 밀도 정보
import androidx.compose.ui.res.dimensionResource // dimens.xml 값 읽기
import androidx.compose.ui.unit.TextUnit // 글자 크기 타입

@Composable // dimens.xml의 sp 값을 글자 크기로 바꿔주는 도우미
fun spResource(@DimenRes id: Int): TextUnit =
    with(LocalDensity.current) { dimensionResource(id).toSp() } // dp → sp 변환 (글자 확대 설정 유지)
