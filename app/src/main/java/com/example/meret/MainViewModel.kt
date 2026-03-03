package com.example.meret

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

class MainViewModel : ViewModel() {

    private val _inputText = MutableLiveData<String>()
    val inputText: LiveData<String> = _inputText

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _response = MutableLiveData<String?>()
    val response: LiveData<String?> = _response

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    fun setTranscribedText(text: String) {
        _inputText.value = text
    }

    fun sendTextToApi(text: String) {
        _isLoading.value = true
        _error.value = null
        _response.value = null

        CoroutineScope(Dispatchers.Main).launch {
            try {
                val result = withContext(Dispatchers.IO) {
                    makeApiCall(text)
                }
                _response.value = result
            } catch (e: Exception) {
                Log.e("MainViewModel", "API call failed", e)
                _error.value = "Failed to send: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun makeApiCall(text: String): String {
        val jsonMediaType = "application/json; charset=utf-8".toMediaType()
        val requestBody = """{"text": "$text"}""".toRequestBody(jsonMediaType)

        val request = Request.Builder()
            .url("https://demetra.manti.by/api/v1/tickets/")
            .post(requestBody)
            .build()

        client.newCall(request).execute().use { response ->
            return if (response.isSuccessful) {
                response.body?.string() ?: "Empty response"
            } else {
                throw Exception("HTTP ${response.code}: ${response.message}")
            }
        }
    }
}
