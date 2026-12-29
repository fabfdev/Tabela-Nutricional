package br.com.fabfdev.tabelanutricional.feature.signin

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fabfdev.tabelanutricional.core.ui.R
import br.com.fabfdev.tabelanutricional.core.ui.button.PrimaryButton
import br.com.fabfdev.tabelanutricional.core.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.core.ui.theme.Sizing
import br.com.fabfdev.tabelanutricional.core.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.core.ui.theme.Typography

@Composable
fun SignInScreen(
    modifier: Modifier = Modifier,
    uiState: SignInUiState,
    onEvent: (SignInEvent) -> Unit,
    onNavigateToHome: () -> Unit,
) {
    val sizing = LocalSizing.current

    var email by rememberSaveable { mutableStateOf(uiState.email) }
    var password by remember { mutableStateOf(uiState.password) }
    var keepConnected by rememberSaveable { mutableStateOf(uiState.keepConnected) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        SignInHeader(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(vertical = sizing.xl),
            sizing = sizing,
        )

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(topStart = sizing.xl, topEnd = sizing.xl),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding()
                    .imePadding()
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(
                            start = sizing.xl,
                            end = sizing.xl,
                            top = sizing.x2l,
                            bottom = sizing.lg
                        )
                ) {
                    Text(
                        text = "Entrar",
                        style = Typography.headlineMedium.copy(color = MaterialTheme.colorScheme.onBackground)
                    )
                    Spacer(modifier = Modifier.height(sizing.xs))
                    Text(
                        text = "Acesse suas receitas saudáveis favoritas",
                        style = Typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSecondary),
                    )
                    Spacer(modifier = Modifier.height(sizing.xl))
                    LabeledTextField(
                        label = "E-mail",
                        value = email,
                        onValueChange = { entry ->
                            email = entry
                            onEvent(SignInEvent.EmailChanged(entry))
                        },
                        placeholder = "seu@email.com",
                        error = if (uiState.isEmailError) "E-mail inválido" else null
                    )
                    Spacer(modifier = Modifier.height(sizing.md))
                    PasswordField(
                        value = password,
                        onValueChange = {
                            entry -> password = entry
                            onEvent(SignInEvent.PasswordChanged(entry))
                        },
                        error = if (uiState.isPasswordError) "Senha inválida" else null,
                        onDone = {}
                    )
                    LabeledCheckbox(
                        text = "Continuar conectado",
                        checked = keepConnected
                    ) {
                        keepConnected = !keepConnected
                        onEvent(SignInEvent.KeepConnectedChanged(keepConnected))
                    }
                    Spacer(modifier = Modifier.height(sizing.md))
                    PrimaryButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(sizing.x3l),
                        text = "Acessar",
                        onClick = {
                            onEvent(SignInEvent.Submit)
                        },
                        isLoading = uiState.isLoading,
                    )
                }
                SignUpFooter(onClick = {})
            }
        }
    }
}

@Composable
private fun SignInHeader(modifier: Modifier = Modifier, sizing: Sizing = LocalSizing.current) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            space = sizing.xs,
            alignment = Alignment.CenterHorizontally
        )
    ) {
        Image(
            painterResource(id = R.drawable.ic_nutrichef),
            contentDescription = "",
            modifier = Modifier.size(32.dp),
        )
        Text(
            text = stringResource(id = R.string.app_name),
            style = Typography.headlineLarge.copy(color = MaterialTheme.colorScheme.primary)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignInHeaderPreview() {
    TabelaNutricionalTheme {
        SignInHeader()
    }
}

@Composable
fun LabeledTextField(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    sizing: Sizing = LocalSizing.current,
    error: String? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(sizing.xs)
    ) {
        Text(
            text = label,
            style = Typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSecondary)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(text = placeholder) },
            trailingIcon = trailingIcon,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = true,
            shape = RoundedCornerShape(sizing.sm),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = MaterialTheme.colorScheme.onSecondary,
                focusedBorderColor = MaterialTheme.colorScheme.onSurface,
                unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSecondary,
                focusedPlaceholderColor = MaterialTheme.colorScheme.onSecondary,
            ),
            isError = error != null,
            supportingText = error?.let { message -> { Text(text = message) } }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LabeledTextFieldPreview() {
    TabelaNutricionalTheme {
        LabeledTextField(
            label = "E-mail",
            value = "",
            onValueChange = {},
            placeholder = "seu@email.com"
        )
    }
}

@Composable
fun PasswordField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    error: String? = null,
    onDone: () -> Unit,
) {
    var isVisible by remember { mutableStateOf(false) }

    LabeledTextField(
        modifier = modifier,
        label = "Senha",
        value = value,
        onValueChange = onValueChange,
        placeholder = "Sua senha de acesso",
        visualTransformation = if (isVisible) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done,
        ),
        keyboardActions = KeyboardActions(onDone = { onDone() }),
        error = error,
        /*trailingIcon = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    painter = painterResource(
                        id = if (visible) R.drawable.ic_eye_open else R.drawable.ic_eye_closed
                    ),
                    contentDescription = if (visible) "Ocultar senha" else "Mostrar senha",
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
        }*/

    )
}

@Composable
fun LabeledCheckbox(
    modifier: Modifier = Modifier,
    sizing: Sizing = LocalSizing.current,
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val shape = RoundedCornerShape(sizing.sm)
    val color =
        if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    val borderColor =
        if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSecondary

    Row(
        modifier = modifier
            .toggleable(
                value = checked,
                role = Role.Checkbox,
                onValueChange = onCheckedChange,
            )
            .padding(vertical = sizing.md),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(sizing.xs)
    ) {
        Box(
            modifier = Modifier
                .size(sizing.lg)
                .clip(shape)
                .background(color)
                .border(
                    width = 1.dp,
                    color = borderColor,
                    shape = shape
                ),
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Icon(
                    painterResource(id = R.drawable.ic_check),
                    contentDescription = "",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
        Text(
            text = text,
            style = Typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onBackground)
        )
    }
}

@Composable
fun SignUpFooter(
    modifier: Modifier = Modifier,
    sizing: Sizing = LocalSizing.current,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                start = sizing.xl,
                end = sizing.xl,
            )
    ) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = sizing.md),
            horizontalArrangement = Arrangement.spacedBy(
                space = sizing.xs,
                alignment = Alignment.CenterHorizontally
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Não tem uma conta?",
                style = Typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onBackground)
            )
            Text(
                text = "Criar conta",
                style = Typography.headlineMedium.copy(color = MaterialTheme.colorScheme.primary),
                modifier = Modifier.clickable(
                    role = Role.Button,
                    onClick = onClick
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpFooterPreview() {
    TabelaNutricionalTheme {
        SignUpFooter(onClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun LabeledCheckboxPreview() {
    TabelaNutricionalTheme {
        LabeledCheckbox(
            text = "Continuar conectado",
            checked = true,
        ) { }
    }
}

@Preview(showBackground = true)
@Composable
private fun PasswordFieldPreview() {
    TabelaNutricionalTheme {
        PasswordField(
            value = "",
            onValueChange = {},
            onDone = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignInScreenPreview() {
    TabelaNutricionalTheme {
        SignInScreen(
            onEvent = {},
            uiState = SignInUiState(),
            onNavigateToHome = {}
        )
    }
}