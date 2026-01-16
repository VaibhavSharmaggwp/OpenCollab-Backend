package com.example.opencollabui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.opencollabui.data.GithubApiService
import com.example.opencollabui.data.GithubIssue
import io.ktor.utils.io.printStack
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ExploreViewModel: ViewModel() {

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage
    private val apiService = GithubApiService()

    // This 'StateFlow' acts as a live stream of data that the UI watches
    private val _issues = MutableStateFlow<List<GithubIssue>>(emptyList())
    val issues: StateFlow<List<GithubIssue>> = _issues


    init {
        // Fetch issues as soon as the app starts
        fetchIssues()
    }

    fun fetchIssues() {
        viewModelScope.launch {
            try {
                _errorMessage.value = "Connecting to ${apiService.baseUrl}..." // Visual Progress
                val result = apiService.getExploreIssues()
                _issues.value = result
                _errorMessage.value = null
            } catch (e: Exception) {
                // This will show the EXACT error on your phone screen
                _errorMessage.value = "ERROR: ${e.localizedMessage ?: "Unknown Error"}"
                e.printStackTrace()
            }
        }
    }
}