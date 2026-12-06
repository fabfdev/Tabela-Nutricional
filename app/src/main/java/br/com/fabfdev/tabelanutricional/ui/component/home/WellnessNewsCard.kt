package br.com.fabfdev.tabelanutricional.ui.component.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import br.com.fabfdev.tabelanutricional.R
import br.com.fabfdev.tabelanutricional.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.ui.theme.Typography
import java.util.UUID

enum class WellnessNewsTag(
    val description: String
) {
    WELLNESS("Bem-estar"),
    NUTRITION("Nutrição"),
    FOOD_EDUCATION("Educação alimentar"),
}

data class WellnessNews(
    val id: UUID = UUID.randomUUID(),
    val title: String,
    @DrawableRes val imageRes: Int,
    val readTimeInMinutes: Int,
    val tags: List<WellnessNewsTag>
)

@Composable
fun WellnessNewsCard(modifier: Modifier = Modifier, wellnessNews: WellnessNews) {
    val sizing = LocalSizing.current
    Column(modifier = modifier) {
        Image(
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop,
            painter = painterResource(id = wellnessNews.imageRes),
            contentDescription = stringResource(id = R.string.imagem_noticia_saude_em_foco)
        )
        LazyRow(
            modifier = Modifier.padding(top = sizing.sm),
            horizontalArrangement = Arrangement.spacedBy(sizing.xs)
        ) {
            items(count = wellnessNews.tags.size) { index ->
                Text(
                    modifier = Modifier
                        .border(
                            width = sizing.x1,
                            color = MaterialTheme.colorScheme.onSurface,
                            shape = RoundedCornerShape(sizing.xs)
                        )
                        .padding(horizontal = sizing.sm),
                    text = wellnessNews.tags[index].description,
                    style = Typography.titleSmall.copy(fontSize = 12.sp),
                )
            }
        }
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = sizing.md),
            text = wellnessNews.title,
            style = Typography.titleSmall,
            minLines = 3,
            maxLines = 4,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = stringResource(
                R.string.tempo_de_leitura_da_noticia,
                wellnessNews.readTimeInMinutes
            ),
            style = Typography.titleSmall.copy(color = MaterialTheme.colorScheme.onSecondary)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WellnessNewsCardListPreview() {
    TabelaNutricionalTheme {
        LazyRow(
            modifier = Modifier.padding(LocalSizing.current.md),
            horizontalArrangement = Arrangement.spacedBy(LocalSizing.current.sm)
        ) {
            items(count = 3) {
                WellnessNewsCard(
                    modifier = Modifier.width(LocalSizing.current.x4l),
                    wellnessNews = WellnessNews(
                        imageRes = R.drawable.img_nutritional_news_1,
                        tags = listOf(
                            WellnessNewsTag.WELLNESS,
                            WellnessNewsTag.NUTRITION
                        ),
                        title = "A importância da tabela nutricional na alimentação consciente",
                        readTimeInMinutes = 5
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WellnessNewsCardPreview() {
    TabelaNutricionalTheme {
        WellnessNewsCard(
            modifier = Modifier
                .padding(LocalSizing.current.md)
                .width(LocalSizing.current.x4l),
            wellnessNews = WellnessNews(
                imageRes = R.drawable.img_nutritional_news_1,
                tags = listOf(
                    WellnessNewsTag.WELLNESS,
                    WellnessNewsTag.NUTRITION
                ),
                title = "A importância da tabela nutricional na alimentação consciente",
                readTimeInMinutes = 5
            )
        )
    }
}