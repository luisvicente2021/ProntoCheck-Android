package com.vrtecnologias.prontocheck.di

import com.vrtecnologias.prontocheck.RelojRepository
import com.vrtecnologias.prontocheck.data.network.RetrofitClient
import com.vrtecnologias.prontocheck.data.repository.EmpleadoRepository
import com.vrtecnologias.prontocheck.data.repository.UserRepository
import com.vrtecnologias.prontocheck.ui.Incidencias.IncidenciasRepository
import com.vrtecnologias.prontocheck.ui.cuadrante.CuadranteRepository
import com.vrtecnologias.prontocheck.ui.gestionUbicaciones.GestionUbicacionesRepository
import com.vrtecnologias.prontocheck.ui.productos.InventarioRepository

/**
 * Contenedor manual de dependencias de la app.
 *
 * Por que existe: centraliza la creacion de repositorios y evita que cada
 * Activity conozca directamente el singleton de Retrofit.
 *
 * Ventaja: el proyecto gana un punto unico para cambiar implementaciones,
 * configurar mocks o migrar despues a Hilt/Koin sin tocar todas las pantallas.
 */
object AppDependencies {
    private val api = RetrofitClient.instance

    val userRepository by lazy { UserRepository(api) }
    val empleadoRepository by lazy { EmpleadoRepository(api) }
    val incidenciasRepository by lazy { IncidenciasRepository(api) }
    val gestionUbicacionesRepository by lazy { GestionUbicacionesRepository(api) }
    val inventarioRepository by lazy { InventarioRepository(api) }
    val relojRepository by lazy { RelojRepository(api) }
    val cuadranteRepository by lazy { CuadranteRepository(empleadoRepository) }
}
