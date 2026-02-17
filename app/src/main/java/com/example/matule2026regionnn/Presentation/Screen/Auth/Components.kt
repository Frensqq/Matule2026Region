package com.example.matule2026regionnn.Presentation.Screen.Auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.Indication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.matule2026regionnn.R
import com.example.uikit.Components.SpacerH
import com.example.uikit.Components.SpacerW
import com.example.uikit.UI.Accent
import com.example.uikit.UI.Black
import com.example.uikit.UI.Description
import com.example.uikit.UI.InputBg
import com.example.uikit.UI.Typography
import com.example.uikit.UI.White
import kotlinx.coroutines.delay

@Composable
fun HeaderAuth(titleText: String, text: String){
    Row(modifier = Modifier.fillMaxWidth()) {
        Image(bitmap = ImageBitmap.imageResource(R.drawable.emojies),
            contentDescription = null, modifier = Modifier.size(32.dp))

        SpacerW(16)

        Text(titleText, style = Typography().Title1Heavy)
    }
    SpacerH(25)
    Text(text = text, style = Typography().TextRegular)
}

@Composable
fun circleButton(number: Int, onClick: (Int) -> Unit, state: Boolean = false){

    val interaction = remember { MutableInteractionSource() }
    val isCurrentPressed by interaction.collectIsPressedAsState()

    val isPressed = isCurrentPressed || state


    Box(modifier = Modifier.size(80.dp)
        .clip(CircleShape)
        .background(if (isPressed) Accent else InputBg)
        .clickable(
            interactionSource = interaction,
            indication = null,
            onClick = {onClick(number)}
        ),
        Alignment.Center
    ) {
        Text(text = number.toString(), style =  Typography().Title1Semibold,
            color = if (isPressed) White else Black)
    }
}

@Composable
fun keyBoard(onPin: (List<Int>) -> Unit = {}){

    var pin by remember { mutableStateOf(emptyList<Int>()) }
    var pressedButton by remember { mutableStateOf<Int?>(null) }

    val handleButtonClick = { buttonNumber: Int ->
        pressedButton = buttonNumber
        pin = if (pin.size < 4) pin + buttonNumber else listOf(buttonNumber)
        onPin(pin)
    }

    Column(
        Modifier.width(288.dp)
    ) {
        LazyRow(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center) {
            items(4){it ->
                Box(modifier = Modifier.padding(6.dp).size(16.dp).clip(CircleShape)
                    .background(if (pin.size>it) Accent else White)
                    .border(1.dp, Accent, shape =CircleShape))
            }
        }

        SpacerH(60)

        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalItemSpacing = 24.dp
        ) {
            items(9){it ->
                circleButton(it+1, onClick = {
                    handleButtonClick(it)
                },pressedButton == it+1)
            }
        }
        SpacerH(24)

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            SpacerW(80)

            circleButton(
                number = 0,
                onClick = {
                    handleButtonClick(0)
                }, pressedButton == 0
            )

            Box(Modifier.size(80.dp), Alignment.Center) {
                Icon(
                    painter = painterResource(R.drawable.del_icon),
                    contentDescription = null,
                    tint = if (pin.isNotEmpty()) Black else Description,
                    modifier = Modifier.clickable(pin.isNotEmpty()) {
                        pin = pin.dropLast(1)
                        onPin(pin)
                    }
                )
            }
        }

    }

    LaunchedEffect(pressedButton) {
        pressedButton?.let {
            delay(100)
            pressedButton = null
        }
    }


}

@Preview
@Composable
fun PreviewkeyBoard() {
    var pinArray by remember { mutableStateOf(mutableListOf<Int>()) }

    Column(modifier = Modifier.fillMaxSize()) {
        keyBoard { currentPinArray ->
            pinArray = currentPinArray.toMutableList()
        }

        Text(pinArray.toString(), color = White)
    }
}

@Preview
@Composable
fun PreviewKeyButton(){

    var number by remember { mutableStateOf(0) }

    Column() {

        Text(number.toString(), color = White)

        circleButton(1, { currentNum ->
            number = currentNum
        })

        circleButton(2, { currentNum ->
            number = currentNum
        })

        circleButton(3, { currentNum ->
            number = currentNum
        })

        circleButton(4, { currentNum ->
            number = currentNum
        })

    }
}