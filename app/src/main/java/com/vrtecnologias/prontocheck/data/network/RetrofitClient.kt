package com.vrtecnologias.prontocheck.data.network

import android.util.Log
import com.vrtecnologias.prontocheck.data.network.SupabaseApi
import com.vrtecnologias.prontocheck.BuildConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    private const val BASE_URL = BuildConfig.SUPABASE_URL
    private const val API_KEY = BuildConfig.SUPABASE_KEY

    private var accessToken: String? = null

    fun setAccessToken(token: String?) {
        accessToken = token
    }

    private val client: OkHttpClient by lazy {
        // CORREGIDO: Declaración única y limpia del interceptor de logs
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
            redactHeader("Authorization")
            redactHeader("apikey")
        }

        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val original = chain.request()
                val token = accessToken ?: API_KEY

                val requestBuilder = original.newBuilder()
                    .header("apikey", API_KEY)
                    .header("Content-Type", "application/json")
                    // 'representation' permite recibir los datos creados (como la fecha del servidor)
                    .header("Prefer", "return=representation")
                    .header("Authorization", "Bearer $token")
                    .method(original.method, original.body)

                Log.d("AUTH_DEBUG", "Retrofit usando token: ${if (accessToken != null) "Usuario" else "Anon Key"}")

                chain.proceed(requestBuilder.build())
            }
            .addInterceptor(logging)
            .build()
    }

    val instance: SupabaseApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SupabaseApi::class.java)
    }
}