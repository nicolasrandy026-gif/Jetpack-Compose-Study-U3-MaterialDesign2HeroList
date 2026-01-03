package com.jetpackcomposeexecise.superhero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jetpackcomposeexecise.superhero.data.Hero
import com.jetpackcomposeexecise.superhero.data.HeroesRepository
import com.jetpackcomposeexecise.superhero.ui.theme.SuperHero2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperHero2Theme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SuperHero2App()
                }
            }
        }
    }
}
@Composable
//整体界面：框架，title、列表LazyColumn
fun SuperHero2App(
    modifier: Modifier = Modifier
){
    //模拟获取数据
    val heroList = HeroesRepository.heroes
    //创建框架：title、列表
    Scaffold(
        topBar = { HeroAppTitle(Modifier) }
    ) {
        LazyColumn(
            modifier = Modifier.padding(it), //填充系统边界（具体用法待学习）
            contentPadding =
                PaddingValues(dimensionResource(R.dimen.padding_medium)), //填充列表的左右边距
            verticalArrangement = Arrangement.spacedBy(8.dp) //垂直方向上Card之间的间距
        ) {
            items(heroList){
                SuperHeroItem(it)
            }
        }
    }
}

@Composable
//组件：单个卡片
fun SuperHeroItem(
    hero: Hero,
    modifier: Modifier = Modifier
){
    Card( //设置卡片属性：宽度、圆角、背景色、阴影高度
        modifier = modifier
            .fillMaxWidth(),
        shape = MaterialTheme.shapes.medium, //设置形状-圆角
        colors = CardDefaults.cardColors(    //设置背景色
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        elevation = CardDefaults.cardElevation(//设置阴影高度
            defaultElevation =
                dimensionResource(R.dimen.card_elevation) //等价于defaultElevation = 12.dp
        )
    ) { //设置Card子组件：文本信息、间隔符、头像icon
        Row(
            modifier = Modifier
                .padding(dimensionResource(R.dimen.padding_medium))
                .fillMaxWidth()
        ) {
            //子组件1：文本信息组件
            Column(
                modifier = Modifier
                    .height(dimensionResource(R.dimen.item_height))
                    .weight(1f), //设置权重，便于其他组件对其
            ) {
                Text(
                    text = stringResource(hero.nameRes),
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = stringResource(hero.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            //子组件2：间隔符组件
            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.padding_medium)))
            //子组件3：头像icon组件
            Image(
                modifier = Modifier
                    .size(dimensionResource(R.dimen.image_size))//设置图片尺寸
                    .clip(MaterialTheme.shapes.small), //设置图片裁剪方式：圆角
                painter = painterResource(hero.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop //图片显示方式：等比例填充
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//应用顶部的标题
fun HeroAppTitle(
    modifier: Modifier = Modifier
){
    CenterAlignedTopAppBar( //标题组件，默认title居中对其
        modifier = modifier,
        title = {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayLarge
            )
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SuperHero2Theme {
        SuperHeroItem(HeroesRepository.heroes[0])
    }
}