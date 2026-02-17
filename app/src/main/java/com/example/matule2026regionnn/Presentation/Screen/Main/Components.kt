package com.example.matule2026regionnn.Presentation.Screen.Main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.size.Size
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.State.MainState
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import com.example.uikit.Card.CardBackground
import com.example.uikit.Card.PrimaryCard
import com.example.uikit.Components.CategoryMenu
import com.example.uikit.Components.SpacerH
import com.example.uikit.Components.SpacerW
import com.example.uikit.Controls.Counter
import com.example.uikit.R
import com.example.uikit.UI.Black
import com.example.uikit.UI.Description
import com.example.uikit.UI.Placeholder
import com.example.uikit.UI.Typography

@Composable
fun PromoAndNews(state: MainState, viewModel: MainViewModel){
    SpacerH(28)
    Text(
        "Акции и новости",
        style = Typography().Title3Semibold,
        color = Placeholder,
        modifier = Modifier.padding(horizontal = 20.dp)
    )
    SpacerH(16)

    LazyRow(
    ) {
        item { SpacerW(20) }
        items(state.ListNews){item->
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(
                        viewModel.getImage(
                            item.collectionId,
                            item.id,
                            item.newsImage
                        )
                    ).size(Size.ORIGINAL).build(),
                contentDescription = null,
                modifier = Modifier.height(152.dp).width(270.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.FillWidth
            )
            SpacerW(16)
        }
        item { SpacerW(20) }
    }
}


@Composable
fun cardCart(titleText: String, cost:Int, countStart:Int,
             onCountChange: (Int) -> Unit, onClickIcon: () -> Unit ){

    var count by remember { mutableStateOf(countStart) }

    CardBackground {

        Column(
            modifier = Modifier.fillMaxWidth().height(138.dp),
            verticalArrangement = Arrangement.SpaceBetween
        )
        {
            Row(
                Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    titleText, style = Typography().HeadlineMedium,
                    maxLines = 2, color = Black, modifier = Modifier.fillMaxWidth(0.9f)
                )
                Icon(
                    painter = painterResource(R.drawable.icon_close),
                    contentDescription = null, Modifier.size(20.dp).clickable{
                        onClickIcon()
                    },
                    tint = Description,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(start = 20.dp, bottom = 20.dp, end = 9.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Text("$cost ₽", style = Typography().Title3Medium, color = Black)

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Text("$count штук", style = Typography().TextRegular, color = Black)

                    SpacerW(42)

                    Counter(
                        count = count,
                        countChange = { newCount ->
                            count = newCount
                            onCountChange(newCount)
                        }
                    )
                }
            }
        }
    }
}

fun TabNavigate( viewModel: MainViewModel, navController: NavController){
    val  state = viewModel.state

        if (state.cutrnetTabCategory == "Главная"){
            navController.navigate(NavigationRoutes.MAINSCREEN)
        }
        if (state.cutrnetTabCategory == "Каталог"){
            navController.navigate(NavigationRoutes.MAINSCREEN)
        }
        if (state.cutrnetTabCategory == "Заказы"){
            navController.navigate(NavigationRoutes.ORDER)
        }
        if (state.cutrnetTabCategory == "Профиль"){
             navController.navigate(NavigationRoutes.PROFILE)
        }
}

