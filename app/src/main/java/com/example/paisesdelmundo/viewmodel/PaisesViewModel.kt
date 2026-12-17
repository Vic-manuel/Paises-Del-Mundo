package com.example.paisesdelmundo.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.paisesdelmundo.model.Pais
import com.example.paisesdelmundo.network.RetrofitClient
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class PaisesViewModel: ViewModel() {
    // Lista de países
    private val _paises = MutableLiveData<List<Pais>>(emptyList())
    val paises: LiveData<List<Pais>> = _paises

    // Estado de carga
    private val _cargando = MutableLiveData<Boolean>(false)
    val cargando: LiveData<Boolean> = _cargando

    // Mensaje de error
    private val _error = MutableLiveData<String?>(null)
    val error: LiveData<String?> = _error

    // Función pública para consultar los países
    fun obtenerPaises() {

        if (_cargando.value == true) return

        _cargando.value = true
        _error.value = null

        viewModelScope.launch {

            try {

                val listaPaises = mutableListOf<Pais>()

                val limit = 100
                var offset = 0
                var hayMas = true

                while (hayMas) {

                    val respuesta = RetrofitClient.api.obtenerPaises(
                        limit = limit,
                        offset = offset
                    )

                    val datos = respuesta.data

                    listaPaises.addAll(datos.objects)

                    hayMas = datos.meta.more

                    offset += limit

                }

                // Ordenar alfabéticamente los países
                _paises.value = listaPaises.sortedBy {
                    it.names.common
                }

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _error.value = e.message
                    ?: "Error al consultar los países"

            } finally {

                _cargando.value = false

            }

        }

    }
}