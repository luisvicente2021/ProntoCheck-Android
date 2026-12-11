package com.vrtecnologias.prontocheck

import com.vrtecnologias.prontocheck.BuildConfig
import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    @Test
    fun verifySupabaseConfig() {
        // Verifica que las constantes no estén vacías
        // Si el paquete cambió mal, esto no compilará o dará error
        assertFalse("La URL de Supabase está vacía", BuildConfig.SUPABASE_URL.isEmpty())
        assertFalse("La KEY de Supabase está vacía", BuildConfig.SUPABASE_KEY.isEmpty())

        //   println("URL detectada: ${BuildConfig.SUPABASE_URL}")
    }

    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }
}