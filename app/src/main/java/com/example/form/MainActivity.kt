package com.example.form

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.form.ui.theme.FormTheme
import java.util.Calendar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FormTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FormularioCompleto(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioCompleto(modifier: Modifier = Modifier) {

    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var anioNacimiento by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var aceptaTerminos by remember { mutableStateOf(false) }
    var estudios by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var resultado by remember { mutableStateOf("") }

    val anioActual = Calendar.getInstance().get(Calendar.YEAR)
    val listaEstudios = listOf("Primaria", "Secundaria", "Universidad", "Posgrado")

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Formulario Completo",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = apellido,
            onValueChange = { apellido = it },
            label = { Text("Apellido") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = anioNacimiento,
            onValueChange = { anioNacimiento = it },
            label = { Text("Año de nacimiento") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text("Género")

        Column(Modifier.selectableGroup()) {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = genero == "Masculino",
                    onClick = { genero = "Masculino" }
                )
                Text("Masculino")
            }

            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = genero == "Femenino",
                    onClick = { genero = "Femenino" }
                )
                Text("Femenino")
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = estudios,
                onValueChange = {},
                readOnly = true,
                label = { Text("Nivel de estudios") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listaEstudios.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            estudios = it
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(
                checked = aceptaTerminos,
                onCheckedChange = { aceptaTerminos = it }
            )
            Text("Acepto los términos y condiciones")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (nombre.isBlank() || apellido.isBlank() || anioNacimiento.isBlank()
                    || genero.isBlank() || estudios.isBlank() || !aceptaTerminos
                ) {
                    resultado = " Por favor completa todos los campos"
                } else {
                    try {
                        val edad = anioActual - anioNacimiento.toInt()

                        resultado = """
                             Registro exitoso

                            Nombre: $nombre $apellido
                            Edad: $edad años
                            Género: $genero
                            Estudios: $estudios
                        """.trimIndent()
                    } catch (e: Exception) {
                        resultado = " Año inválido"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Enviar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(resultado)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFormulario() {
    FormTheme {
        FormularioCompleto()
    }
}