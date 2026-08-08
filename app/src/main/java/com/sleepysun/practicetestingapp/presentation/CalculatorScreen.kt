package com.sleepysun.practicetestingapp.presentation

import android.content.res.Configuration
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LooksOne
import androidx.compose.material.icons.rounded.LooksTwo
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import com.sleepysun.practicetestingapp.R
import com.sleepysun.practicetestingapp.domain.InputError
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.CALCULATE_BUTTON
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.CLEAR_BUTTON
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.FIRST_NUMBER_ERROR
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.FIRST_NUMBER_FIELD
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.HISTORY_BUTTON
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.RESULT_CARD
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.RESULT_TEXT
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.SECOND_NUMBER_ERROR
import com.sleepysun.practicetestingapp.presentation.CalculatorTestTags.SECOND_NUMBER_FIELD
import com.sleepysun.practicetestingapp.ui.theme.PracticeTestingAppTheme

/** Stateful entry point: the only place that knows a [CalculatorViewModel] exists. */
@Composable
fun CalculatorRoute(
    viewModel: CalculatorViewModel,
    onHistoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    CalculatorScreen(
        uiState = uiState,
        onFirstNumberChange = viewModel::onFirstNumberChange,
        onSecondNumberChange = viewModel::onSecondNumberChange,
        onCalculateClick = viewModel::onCalculateClick,
        onClearClick = viewModel::onClearClick,
        onHistoryClick = onHistoryClick,
        modifier = modifier,
    )
}

/** Stateless screen — state in, events out. This is what UI tests drive directly. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    uiState: CalculatorUiState,
    onFirstNumberChange: (String) -> Unit,
    onSecondNumberChange: (String) -> Unit,
    onCalculateClick: () -> Unit,
    onClearClick: () -> Unit,
    onHistoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val secondFieldFocusRequester = remember { FocusRequester() }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.calculator_title)) },
                colors = TopAppBarDefaults.topAppBarColors(),
                actions = {
                    IconButton(
                        onClick = onHistoryClick,
                        modifier = Modifier.testTag(HISTORY_BUTTON),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.History,
                            contentDescription = stringResource(R.string.history_content_description),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Column(
                modifier = Modifier.widthIn(max = 480.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                NumberField(
                    value = uiState.firstNumber,
                    onValueChange = onFirstNumberChange,
                    label = stringResource(R.string.first_number_label),
                    fieldContentDescription = stringResource(R.string.first_number_content_description),
                    icon = Icons.Rounded.LooksOne,
                    error = uiState.firstNumberError,
                    imeAction = ImeAction.Next,
                    keyboardActions = KeyboardActions(
                        onNext = { secondFieldFocusRequester.requestFocus() },
                    ),
                    fieldTestTag = FIRST_NUMBER_FIELD,
                    errorTestTag = FIRST_NUMBER_ERROR,
                )

                NumberField(
                    value = uiState.secondNumber,
                    onValueChange = onSecondNumberChange,
                    label = stringResource(R.string.second_number_label),
                    fieldContentDescription = stringResource(R.string.second_number_content_description),
                    icon = Icons.Rounded.LooksTwo,
                    error = uiState.secondNumberError,
                    imeAction = ImeAction.Done,
                    keyboardActions = KeyboardActions(
                        onDone = {
                            focusManager.clearFocus()
                            if (uiState.isCalculateEnabled) onCalculateClick()
                        },
                    ),
                    fieldTestTag = SECOND_NUMBER_FIELD,
                    errorTestTag = SECOND_NUMBER_ERROR,
                    modifier = Modifier.focusRequester(secondFieldFocusRequester),
                )

                Column(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(
                        onClick = onCalculateClick,
                        enabled = uiState.isCalculateEnabled,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag(CALCULATE_BUTTON),
                    ) {
                        Text(
                            text = stringResource(R.string.calculate),
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }

                    TextButton(
                        onClick = onClearClick,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .testTag(CLEAR_BUTTON),
                    ) {
                        Text(stringResource(R.string.clear))
                    }
                }

                ResultCard(
                    result = uiState.result,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        }
    }
}

@Composable
private fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    fieldContentDescription: String,
    icon: ImageVector,
    error: InputError?,
    imeAction: ImeAction,
    keyboardActions: KeyboardActions,
    fieldTestTag: String,
    errorTestTag: String,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(imageVector = icon, contentDescription = null) },
        singleLine = true,
        isError = error != null,
        supportingText = error?.let {
            {
                Text(
                    text = stringResource(it.messageRes()),
                    modifier = Modifier.testTag(errorTestTag),
                )
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = imeAction,
        ),
        keyboardActions = keyboardActions,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag(fieldTestTag)
            .semantics { contentDescription = fieldContentDescription },
    )
}

@Composable
private fun ResultCard(
    result: String?,
    modifier: Modifier = Modifier,
) {
    // Held separately so the card still has something to draw while it animates out.
    var lastResult by remember { mutableStateOf("") }
    if (result != null) lastResult = result

    AnimatedVisibility(
        visible = result != null,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
        modifier = modifier,
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            ),
            elevation = CardDefaults.elevatedCardElevation(),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(RESULT_CARD),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = stringResource(R.string.result_label),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                AnimatedContent(
                    targetState = lastResult,
                    label = "result_value",
                ) { value ->
                    Text(
                        text = value,
                        style = MaterialTheme.typography.displaySmall,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag(RESULT_TEXT),
                    )
                }
            }
        }
    }
}

private fun InputError.messageRes(): Int = when (this) {
    InputError.Empty -> R.string.error_empty
    InputError.NotANumber -> R.string.error_not_a_number
}

@Preview(showBackground = true)
@Composable
private fun CalculatorScreenPreview() {
    PracticeTestingAppTheme {
        CalculatorScreen(
            uiState = CalculatorUiState(
                firstNumber = "3",
                secondNumber = "5",
                result = "8",
            ),
            onFirstNumberChange = {},
            onSecondNumberChange = {},
            onCalculateClick = {},
            onClearClick = {},
            onHistoryClick = {},
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun CalculatorScreenErrorPreview() {
    PracticeTestingAppTheme {
        CalculatorScreen(
            uiState = CalculatorUiState(
                firstNumber = "abc",
                secondNumber = "5",
                firstNumberError = InputError.NotANumber,
            ),
            onFirstNumberChange = {},
            onSecondNumberChange = {},
            onCalculateClick = {},
            onClearClick = {},
            onHistoryClick = {},
        )
    }
}
