package com.example.opencollabui.data

import kotlinx.serialization.Serializable


@Serializable
data class GithubIssue(
    val id: Long,
    val title: String,
    val html_url: String,
    val state: String,
    val body: String? = null,
    val labels: List<GithubLabel> = emptyList() // Added safety for empty labels
)


@Serializable
data class GithubLabel(
    val name: String,
    val color: String
)