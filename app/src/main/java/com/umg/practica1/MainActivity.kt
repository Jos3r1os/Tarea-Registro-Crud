package com.umg.practica1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.umg.practica1.ui.theme.Practica1Theme
import kotlinx.coroutines.launch
import org.w3c.dom.Text


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    com.umg.practica1.Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val personasDao =db.personasDao()

    // observa datos en tiempo real
    val personasList: List<Personas> by personasDao.getAllPersonas().collectAsState(initial = emptyList<Personas>())

    //variables app
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "INGRESO DE CONTACTO",
            fontSize = 20.sp,
            style = MaterialTheme.typography.titleMedium

        )
        Spacer(modifier = Modifier.height(15.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,

            ) {

                OutlinedTextField(
                    value = nombre,
                    onValueChange = {nombre = it},
                    label = {Text("Nombre *")},
                    leadingIcon = {
                        Icon(Icons.Default.Person, contentDescription = null)
                    },
                )

                OutlinedTextField(
                    value = apellido,
                    onValueChange = {apellido = it},
                    label = {Text("Apellido *")},
                    leadingIcon = {
                        Icon(Icons.Default.Person, contentDescription = null)
                    },
                )

                OutlinedTextField(
                    value = correo,
                    onValueChange = {correo = it},
                    label = {Text("Correo *")},
                    leadingIcon = {
                        Icon(Icons.Default.Email, contentDescription = null)
                    },
                )

                OutlinedTextField(
                    value = telefono,
                    onValueChange = {telefono = it},
                    label = {Text("Telefono *")},
                    leadingIcon = {
                        Icon(Icons.Default.Phone, contentDescription = null)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                OutlinedTextField(
                    value = edad,
                    onValueChange = {edad = it},
                    label = {Text("Edad *")},
                    leadingIcon = {
                        Icon(Icons.Default.DateRange, contentDescription = null)
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick ={
                        nombre = ""
                        apellido = ""
                        correo = ""
                        telefono = ""
                        edad = ""
                    }
                ) {
                    Text("Limpiar Campos")
                }



                Button(
                    onClick = {
                        val telefonoValue = telefono.toInt()
                        val edadValue = edad.toInt()
                        if(nombre.isNotBlank() &&  apellido.isNotBlank()  && correo.isNotBlank() && telefono.isNotBlank() && edad.isNotBlank()){
                            val newPersona = Personas(nombre = nombre, apellido = apellido, correo = correo, telefono = telefonoValue, edad = edadValue)

                            scope.launch {
                                personasDao.insertPersona(newPersona)
                            }
                        }
                    }
                ) {
                    Text("Guardad Datos")
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        personasList.forEach { personas ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("ID: ${personas.id}")
                    Text("Nombre: ${personas.nombre}")
                    Text("Apellido: ${personas.apellido}")
                    Text("Correo: ${personas.correo}")
                    Text("Telefono: ${personas.telefono}")
                    Text("Edad: ${personas.edad}")
                }
            }
            Spacer(modifier = Modifier.height(15.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Practica1Theme {
        Greeting("Android")
    }
}