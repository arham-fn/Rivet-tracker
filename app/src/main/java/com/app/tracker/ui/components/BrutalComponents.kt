package com.app.tracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.app.tracker.ui.theme.*

@Composable
fun BrutalCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    content: @Composable ColumnScope.() -> Unit,
) {
    val persona = LocalPersona.current
    val tokens = persona.palette.tokens(LocalIsDarkTheme.current)
    val shape = MaterialTheme.shapes.medium

    Column(
        modifier = modifier
            .hardShadow(
                color = Color(tokens.shadow),
                offsetX = persona.shapes.shadowOffsetXDp.dp,
                offsetY = persona.shapes.shadowOffsetYDp.dp,
                cornerRadius = persona.shapes.cardTopStartDp.dp,
            )
            .clip(shape)
            .background(containerColor)
            .border(persona.shapes.borderWidthDp.dp, Color(tokens.border), shape)
            .padding(Spacing.lg),
        content = content,
    )
}

@Composable
fun BrutalButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    secondary: Boolean = false,
) {
    val persona = LocalPersona.current
    val tokens = persona.palette.tokens(LocalIsDarkTheme.current)
    val shape = RoundedCornerShape(persona.shapes.buttonRadiusDp.dp)
    val bg = if (secondary) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
    val fg = if (secondary) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onPrimary

    Row(
        modifier = modifier
            .defaultMinSize(minWidth = TouchTargets.minSize, minHeight = TouchTargets.minSize)
            .alpha(if (enabled) 1f else 0.45f)
            .hardShadow(
                color = Color(tokens.shadow),
                offsetX = if (enabled) persona.shapes.shadowOffsetXDp.dp else 0.dp,
                offsetY = if (enabled) persona.shapes.shadowOffsetYDp.dp else 0.dp,
                cornerRadius = persona.shapes.buttonRadiusDp.dp,
            )
            .clip(shape)
            .background(bg)
            .border(persona.shapes.borderWidthDp.dp, Color(tokens.border), shape)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = Spacing.lg, vertical = Spacing.md),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.sm, Alignment.CenterHorizontally),
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, tint = fg, modifier = Modifier.size(18.dp))
        }
        Text(text = text.uppercase(), style = MaterialTheme.typography.labelLarge, color = fg)
    }
}

@Composable
fun BrutalChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val persona = LocalPersona.current
    val tokens = persona.palette.tokens(LocalIsDarkTheme.current)
    val shape = MaterialTheme.shapes.small
    val bg = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
    val fg = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface

    Box(
        modifier = modifier
            .defaultMinSize(minHeight = TouchTargets.minSize)
            .clip(shape)
            .background(bg)
            .border(persona.shapes.borderWidthDp.dp, Color(tokens.border), shape)
            .clickable(role = Role.Checkbox, onClick = onClick)
            .padding(horizontal = Spacing.md, vertical = Spacing.sm),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = label, style = MaterialTheme.typography.labelLarge, color = fg)
    }
}

@Composable
fun BrutalCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
) {
    val persona = LocalPersona.current
    val tokens = persona.palette.tokens(LocalIsDarkTheme.current)
    val shape = RoundedCornerShape(persona.shapes.chipRadiusDp.dp)

    Row(
        modifier = modifier
            .defaultMinSize(minHeight = TouchTargets.minSize)
            .clickable(role = Role.Checkbox) { onCheckedChange(!checked) }
            .padding(vertical = Spacing.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.md),
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(shape)
                .background(if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)
                .border(persona.shapes.borderWidthDp.dp, Color(tokens.border), shape),
            contentAlignment = Alignment.Center,
        ) {
            if (checked) {
                Icon(
                    imageVector = AppIcons.Check,
                    contentDescription = "Checked",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
fun BrutalTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
) {
    val persona = LocalPersona.current
    val tokens = persona.palette.tokens(LocalIsDarkTheme.current)
    val shape = RoundedCornerShape(persona.shapes.buttonRadiusDp.dp)
    val borderColor = if (isError) MaterialTheme.colorScheme.error else Color(tokens.border)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = TouchTargets.minSize)
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface)
            .border(persona.shapes.borderWidthDp.dp, borderColor, shape)
            .padding(horizontal = Spacing.md, vertical = Spacing.md)
            .semantics { contentDescription = placeholder },
        contentAlignment = Alignment.CenterStart,
    ) {
        if (value.isEmpty()) {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSurface),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.onSurface),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
