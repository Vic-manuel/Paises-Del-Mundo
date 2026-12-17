package com.example.paisesdelmundo.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.paisesdelmundo.viewmodel.PaisesViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import java.text.NumberFormat
import java.util.Locale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.background
import androidx.compose.ui.text.style.TextAlign
import com.example.paisesdelmundo.model.Pais

@Composable
fun PaisesScreen(viewModel: PaisesViewModel = viewModel() ) {
    // Observar las variables del ViewModel
    val paises by viewModel.paises.observeAsState(emptyList())
    val cargando by viewModel.cargando.observeAsState(false)
    val error by viewModel.error.observeAsState()


    var busqueda by rememberSaveable {
        mutableStateOf("")
    }

    var paisSeleccionado by remember {
        mutableStateOf<Pais?>(null)
    }

    val paisesFiltrados = remember(paises, busqueda) {

        paises.filter { pais ->
            pais.names.common.contains(
                busqueda.trim(),
                ignoreCase = true
            )
        }

    }

    // Consultar los países al iniciar la pantalla
    LaunchedEffect(Unit) {
        if (paises.isEmpty()) {
            viewModel.obtenerPaises()
        }
    }

    paisSeleccionado?.let { pais ->

        AlertDialog(
            onDismissRequest = {
                paisSeleccionado = null
            },

            title = {
                Text(
                    text = pais.names.common,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            },

            text = {

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    AsyncImage(
                        model = pais.flag.urlPng,
                        contentDescription = "Bandera de ${pais.names.common}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Población",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = NumberFormat.getIntegerInstance(
                            Locale.forLanguageTag("es-MX")
                        ).format(pais.population),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                }

            },

            confirmButton = {

                TextButton(
                    onClick = {
                        paisSeleccionado = null
                    }
                ) {
                    Text("Cerrar")
                }

            },

            containerColor = MaterialTheme.colorScheme.surface

        )

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding()
            .padding(16.dp)
    ) {

        Text(
            text = "Países del mundo",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        when {

            cargando -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        CircularProgressIndicator(
                            modifier = Modifier.size(48.dp),
                            color = MaterialTheme.colorScheme.primary,
                            strokeWidth = 4.dp
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Cargando países...",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Estamos preparando tu viaje por el mundo",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                    }

                }


            }

            error != null -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "🌐",
                            style = MaterialTheme.typography.displayLarge
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "No pudimos cargar los países",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Verifica tu conexión a Internet e inténtalo nuevamente.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                viewModel.obtenerPaises()
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Reintentar")
                        }

                    }

                }

            }

            else -> {

                Text(
                    text = if (busqueda.isBlank()) {
                        "Total de países: ${paises.size}"
                    } else {
                        "Países encontrados: ${paisesFiltrados.size} de ${paises.size}"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it },
                    label = { Text("Buscar país") },
                    placeholder = { Text("Escribe el nombre de un país") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(paisesFiltrados) { pais ->

                        Card(
                            onClick = {
                                paisSeleccionado = pais
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 2.dp
                            )
                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                AsyncImage(
                                    model = pais.flag.urlPng,
                                    contentDescription = "Bandera de ${pais.names.common}",
                                    modifier = Modifier
                                        .width(100.dp)
                                        .height(65.dp),
                                    contentScale = ContentScale.Fit
                                )

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = pais.names.common,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "Población: ${
                                            NumberFormat.getIntegerInstance(
                                                Locale.forLanguageTag("es-MX")
                                            ).format(pais.population)
                                        }",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                }

                            }

                        }


                    }

                }

            }

        }

    }

}