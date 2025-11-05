package com.migueltorres.calculadoraprestaciones.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.migueltorres.calculadoraprestaciones.model.PrestacionesResult

class PrestacionesViewModel : ViewModel() {

    var salario by mutableStateOf("")
        private set
    var diasTrabajados by mutableStateOf("")
        private set
    var tieneAuxilioTransporte by mutableStateOf(false)
        private set
    var resultado by mutableStateOf(PrestacionesResult())
        private set
    var mostrarError by mutableStateOf(false)
        private set
    var mensajeError by mutableStateOf("")
        private set
    companion object {
        const val SALARIO_MINIMO = 1300000
        const val AUXILIO_TRANSPORTE = 162000
        const val DIAS_ANIO = 360
    }

    fun onSalarioChange(nuevoSalario: String) {
        salario = nuevoSalario.filter { it.isDigit() }
    }

    fun onDiasChange(nuevosDias: String) {
        diasTrabajados = nuevosDias.filter { it.isDigit() }
    }

    fun onAuxilioChange(tieneAuxilio: Boolean) {
        tieneAuxilioTransporte = tieneAuxilio
    }


    fun calcularPrestaciones() {

        mostrarError = false
        mensajeError = ""

        try {
            val salarioDouble = salario.toDoubleOrNull()
            if (salarioDouble == null || salarioDouble <= 0) {
                mostrarError = true
                mensajeError = "Por favor ingrese un salario válido mayor a 0"
                return
            }


            val dias = diasTrabajados.toIntOrNull()
            if (dias == null || dias < 1 || dias > 360) {
                mostrarError = true
                mensajeError = "Los días trabajados deben estar entre 1 y 360"
                return
            }

            val diasDouble = dias.toDouble()

            val aplicaAuxilio = tieneAuxilioTransporte &&
                    (salarioDouble <= 2 * SALARIO_MINIMO)

            val prima = (salarioDouble * diasDouble) / DIAS_ANIO

            val cesantias = if (aplicaAuxilio) {
                ((salarioDouble + AUXILIO_TRANSPORTE) * diasDouble) / DIAS_ANIO
            } else {
                (salarioDouble * diasDouble) / DIAS_ANIO
            }

            val interesesCesantias = (cesantias * diasDouble * 0.12) / DIAS_ANIO

            val vacaciones = (salarioDouble * diasDouble) / 720.0


            val total = prima + cesantias + interesesCesantias + vacaciones


            resultado = PrestacionesResult(
                prima = prima,
                cesantias = cesantias,
                interesesCesantias = interesesCesantias,
                vacaciones = vacaciones,
                total = total
            )

        } catch (e: Exception) {
            mostrarError = true
            mensajeError = "Error al calcular: ${e.message}"
        }
    }

    fun limpiarCampos() {
        salario = ""
        diasTrabajados = ""
        tieneAuxilioTransporte = false
        resultado = PrestacionesResult()
        mostrarError = false
        mensajeError = ""
    }
}