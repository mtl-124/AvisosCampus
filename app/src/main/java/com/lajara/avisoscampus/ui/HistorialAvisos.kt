package com.lajara.avisoscampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lajara.avisoscampus.model.Aviso
import com.lajara.avisoscampus.model.Origen

@Composable
fun HistorialAvisos(avisos: List<Aviso>) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Historial",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(8.dp))
            if (avisos.isEmpty()) {
                Text(
                    "Sin avisos todavía",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    avisos.take(20).forEach { aviso ->
                        FilaAviso(aviso)
                    }
                }
            }
        }
    }
}

@Composable
private fun FilaAviso(aviso: Aviso) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF1F1F5), MaterialTheme.shapes.small)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        EtiquetaOrigen(aviso.origen)
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(aviso.titulo, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(aviso.texto, fontSize = 12.sp, color = Color.Gray)
        }
        Spacer(Modifier.width(8.dp))
        Text(aviso.hora, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
private fun EtiquetaOrigen(origen: Origen) {
    val (fondo, color) = when (origen) {
        Origen.BOTON -> Color(0xFF356EA8) to Color.White
        Origen.RECORDATORIO -> Color(0xFFE8A31C) to Color(0xFF3A2A00)
        Origen.MODO_AVION -> Color(0xFF7E57C2) to Color.White
    }
    Surface(color = fondo, shape = MaterialTheme.shapes.small) {
        Text(
            origen.texto,
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}