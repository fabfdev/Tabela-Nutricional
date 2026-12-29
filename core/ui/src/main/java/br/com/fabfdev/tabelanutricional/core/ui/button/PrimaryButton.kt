package br.com.fabfdev.tabelanutricional.core.ui.button

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import br.com.fabfdev.tabelanutricional.core.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.core.ui.theme.Primary
import br.com.fabfdev.tabelanutricional.core.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.core.ui.theme.Typography

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    text: String,
    isLoading: Boolean = false,
    onClick: () -> Unit
) {
    val sizing = LocalSizing.current

    ElevatedButton(
        modifier = modifier,
        colors = ButtonDefaults.elevatedButtonColors(containerColor = Primary),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = sizing.xs),
        shape = RoundedCornerShape(sizing.md),
        onClick = onClick,
        enabled = !isLoading
    ) {
        if (isLoading) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        } else {
            Text(
                text = text,
                style = Typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun PrimaryButtonPreview() {
    TabelaNutricionalTheme {
        PrimaryButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Mais detalhes"
        ) { }
    }
}

@PreviewLightDark
@Composable
private fun PrimaryButtonProgressPreview() {
    TabelaNutricionalTheme {
        PrimaryButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Mais detalhes",
            isLoading = true
        ) { }
    }
}