package com.migueltorres.calculadoraprestaciones.ui.theme


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.migueltorres.calculadoraprestaciones.viewmodel.PrestacionesViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel, modifier: Modifier = Modifier) {

    val formatter = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "CALCULADORA DE\nPRESTACIONES SOCIALES",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Divider(modifier = Modifier.padding(bottom = 16.dp))


        OutlinedTextField(
            value = viewModel.salario,
            onValueChange = { viewModel.onSalarioChange(it) },
            label = { Text("Salario Mensual ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true
        )


        OutlinedTextField(
            value = viewModel.diasTrabajados,
            onValueChange = { viewModel.onDiasChange(it) },
            label = { Text("Días Trabajados (máx 360)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true
        )


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = viewModel.tieneAuxilioTransporte,
                onCheckedChange = { viewModel.onAuxilioChange(it) }
            )
            Text(text = "Recibe Auxilio de Transporte")
        }


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { viewModel.calcularPrestaciones() },
                modifier = Modifier.weight(1f)
            ) {
                Text("CALCULAR")
            }

            OutlinedButton(
                onClick = { viewModel.limpiarCampos() },
                modifier = Modifier.weight(1f)
            ) {
                Text("LIMPIAR")
            }
        }


        if (viewModel.mostrarError) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFEBEE)
                )
            ) {
                Text(
                    text = viewModel.mensajeError,
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp),
                    textAlign = TextAlign.Center
                )
            }
        }


        if (viewModel.resultado.total > 0) {
            Divider(modifier = Modifier.padding(vertical = 16.dp))

            Text(
                text = "RESULTADOS",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Divider(modifier = Modifier.padding(bottom = 16.dp))


            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ResultadoItem("Prima de Servicios:", viewModel.resultado.prima, formatter)
                    ResultadoItem("Cesantías:", viewModel.resultado.cesantias, formatter)
                    ResultadoItem("Intereses s/Cesantías:", viewModel.resultado.interesesCesantias, formatter)
                    ResultadoItem("Vacaciones:", viewModel.resultado.vacaciones, formatter)
                }
            }

            Divider(modifier = Modifier.padding(bottom = 16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TOTAL PRESTACIONES",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = formatter.format(viewModel.resultado.total),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun ResultadoItem(concepto: String, valor: Double, formatter: NumberFormat) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = concepto,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = formatter.format(valor),
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}