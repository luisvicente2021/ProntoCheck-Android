package com.vrtecnologias.prontocheck.ui.productos


import com.vrtecnologias.prontocheck.data.model.Producto
import com.vrtecnologias.prontocheck.data.network.SupabaseApi

class InventarioRepository(private val api: SupabaseApi) {
    suspend fun fetchInventario() = api.getInventario()

    suspend fun updateStock(id: String, nuevoStock: Int) =
        api.actualizarStock("eq.$id", mapOf("stock_actual" to nuevoStock))

    suspend fun saveProducto(producto: Producto) =
        api.insertarProducto(producto)
}
