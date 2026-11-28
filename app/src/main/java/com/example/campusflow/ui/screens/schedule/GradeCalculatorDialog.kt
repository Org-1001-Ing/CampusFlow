package com.example.campusflow.ui.screens.schedule

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.ui.Alignment
import com.example.campusflow.ui.components.liquidGlass
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate

@Composable
fun GradeCalculatorDialog(
    onDismiss: () -> Unit
) {
    var partial1 by remember { mutableStateOf("") }
    var partial2 by remember { mutableStateOf("") }
    var passingGradeStr by remember { mutableStateOf("70") }

    val currentAverage = try {
        val p1 = partial1.toFloatOrNull() ?: 0f
        val p2 = partial2.toFloatOrNull() ?: 0f
        (p1 + p2) / 2
    } catch (e: Exception) { 0f }

    val neededForFinal = try {
        val p1 = partial1.toFloatOrNull() ?: 0f
        val p2 = partial2.toFloatOrNull() ?: 0f
        val passingGrade = passingGradeStr.toFloatOrNull() ?: 70f
        // Suponiendo 3 parciales en total, ¿cuánto necesito en el 3ero?
        (passingGrade * 3) - p1 - p2
    } catch (e: Exception) { 0f }

    val isP1Valid = partial1.isBlank() || (partial1.toFloatOrNull()?.let { it in 0f..100f } == true)
    val isP2Valid = partial2.isBlank() || (partial2.toFloatOrNull()?.let { it in 0f..100f } == true)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .liquidGlass(24),
            colors = CardDefaults.cardColors(containerColor = Color(0x35000000))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0x3000C9FF), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Calculate, contentDescription = null, tint = Color(0xFF00C9FF))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Simulador",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                }

                HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

                Text(
                    text = "Ingresa tus calificaciones actuales para calcular cuánto necesitas en el último parcial.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.7f),
                    lineHeight = 16.sp
                )
                
                OutlinedTextField(
                    value = partial1,
                    onValueChange = { partial1 = it },
                    label = { Text("Parcial 1 (Ej. 85)") },
                    singleLine = true,
                    isError = !isP1Valid,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00C9FF),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedLabelColor = Color(0xFF00C9FF),
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        errorBorderColor = Color(0xFFFF5252),
                        errorLabelColor = Color(0xFFFF5252)
                    )
                )
                if (!isP1Valid) {
                    Text("Valor inválido (0-100)", color = Color(0xFFFF5252), style = MaterialTheme.typography.labelSmall)
                }
                
                OutlinedTextField(
                    value = partial2,
                    onValueChange = { partial2 = it },
                    label = { Text("Parcial 2 (Ej. 60)") },
                    singleLine = true,
                    isError = !isP2Valid,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00C9FF),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedLabelColor = Color(0xFF00C9FF),
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        errorBorderColor = Color(0xFFFF5252),
                        errorLabelColor = Color(0xFFFF5252)
                    )
                )
                if (!isP2Valid) {
                    Text("Valor inválido (0-100)", color = Color(0xFFFF5252), style = MaterialTheme.typography.labelSmall)
                }

                OutlinedTextField(
                    value = passingGradeStr,
                    onValueChange = { passingGradeStr = it },
                    label = { Text("Mínimo Aprobatorio") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00C9FF),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedLabelColor = Color(0xFF00C9FF),
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )

                if (partial1.isNotBlank() || partial2.isNotBlank()) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0x20FFFFFF)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp).fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Promedio Actual: %.1f".format(currentAverage),
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )

                            if (neededForFinal > 100) {
                                Text(
                                    text = "Necesitas %.1f (Imposible con 3 parciales)".format(neededForFinal),
                                    color = Color(0xFFFF5252), // Rojo
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            } else if (neededForFinal <= 0) {
                                Text(
                                    text = "¡Ya estás aprobado! 🎉",
                                    color = Color(0xFF69F0AE), // Verde
                                    fontWeight = FontWeight.Bold
                                )
                            } else {
                                Text(
                                    text = "Necesitas %.1f para pasar".format(neededForFinal),
                                    color = Color(0xFFFFD740), // Amarillo
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00C9FF),
                        contentColor = Color.Black
                    )
                ) {
                    Text("Entendido", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
