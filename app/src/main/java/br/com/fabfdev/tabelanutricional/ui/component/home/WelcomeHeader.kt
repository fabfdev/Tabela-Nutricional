package br.com.fabfdev.tabelanutricional.ui.component.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import br.com.fabfdev.tabelanutricional.R
import br.com.fabfdev.tabelanutricional.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.ui.theme.Typography

@Composable
fun WelcomeHeader(
    modifier: Modifier = Modifier,
    hasNewNotification: Boolean = true,
    onNotificationBellClick: () -> Unit
) {
    val sizing = LocalSizing.current

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier.size(sizing.x2l),
            painter = painterResource(id = R.drawable.img_male_profile),
            contentDescription = stringResource(id = R.string.imagem_perfil_usuario)
        )
        Column(modifier = Modifier
            .weight(1f)
            .padding(sizing.sm)) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Olá, Marcos!",
                style = Typography.headlineMedium,
            )
            Spacer(Modifier.height(sizing.x2))
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Seja bem-vindo de volta",
                style = Typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSecondary),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WelcomeHeaderPreview() {
    val sizing = LocalSizing.current
    TabelaNutricionalTheme {
        WelcomeHeader(modifier = Modifier.padding(sizing.md)) { }
    }
}