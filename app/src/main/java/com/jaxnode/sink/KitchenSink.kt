package com.jaxnode.sink

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun KitchenSinkScreen(
    modifier: Modifier = Modifier
) {
    // Demo state
    var clicks by rememberSaveable { mutableStateOf(0) }
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var checked by rememberSaveable { mutableStateOf(false) }
    var toggled by rememberSaveable { mutableStateOf(true) }
    val options = listOf("Vanilla", "Chocolate", "Strawberry")
    var selected by rememberSaveable { mutableStateOf(options.first()) }
    var slider by rememberSaveable { mutableStateOf(42f) }

    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // TEXT
        Section("Text") {
            Text("Hello, Compose!", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            val rich = buildAnnotatedString {
                append("Styled ")
                withStyle(SpanStyle(color = Color(0xFF6750A4), fontWeight = FontWeight.Bold)) {
                    append("Text")
                }
                append(" with ")
                withStyle(SpanStyle(background = Color(0xFFEADDFF))) {
                    append("AnnotatedString")
                }
            }
            Text(rich)
        }

        // BUTTONS
        Section("Buttons") {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { clicks++ }) { Text("Clicks: $clicks") }
                OutlinedButton(onClick = { clicks = 0 }) { Text("Reset") }
                IconButton(onClick = { clicks++ }) { Icon(Icons.Default.Add, contentDescription = "Add") }
            }
        }

        // TEXT INPUTS
        Section("Text Inputs") {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                leadingIcon = { Icon(Icons.Default.Face, null) },
                modifier = Modifier.fillMaxWidth()
            )
            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )
            Text("Hello, $name — we’ll email you at ${email.ifBlank { "—" }}")
        }

        // CHECKBOX & SWITCH
        Section("Toggles") {
            LabeledRow(
                label = "Accept terms",
                control = {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { checked = it }
                    )
                }
            )
            LabeledRow(
                label = "Enable notifications",
                control = {
                    Switch(
                        checked = toggled,
                        onCheckedChange = { toggled = it }
                    )
                }
            )
        }

        // RADIO GROUP
        Section("Radio Buttons") {
            options.forEach { opt ->
                LabeledRow(
                    label = opt,
                    control = {
                        RadioButton(
                            selected = selected == opt,
                            onClick = { selected = opt }
                        )
                    },
                    onClick = { selected = opt }
                )
            }
            Text("Selected: $selected")
        }

        // SLIDER
        Section("Slider") {
            Slider(
                value = slider,
                onValueChange = { slider = it },
                valueRange = 0f..100f
            )
            Text("Value: ${slider.toInt()}")
        }

        // IMAGES
        Section("Images") {
            // Local drawable (replace with your drawable)
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground), // demo placeholder
                    contentDescription = "Local resource",
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                // Vector icon in a circle avatar style
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .border(1.dp, Color.LightGray, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Face,
                        contentDescription = "Vector",
                    )
                }

                // Network image via Coil
                AsyncImage(
                    model = "https://picsum.photos/200",
                    contentDescription = "Network image",
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun Section(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Surface(
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                content()
            }
        }
    }
}

@Composable
private fun LabeledRow(
    label: String,
    control: @Composable () -> Unit,
    onClick: (() -> Unit)? = null
) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(enabled = onClick != null) { onClick?.invoke() }
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        control()
    }
}

@Preview(showBackground = true, name = "Kitchen Sink (Light)")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Kitchen Sink (Dark)")
@Composable
private fun KitchenSinkPreview() {
    MaterialTheme { KitchenSinkScreen() }
}