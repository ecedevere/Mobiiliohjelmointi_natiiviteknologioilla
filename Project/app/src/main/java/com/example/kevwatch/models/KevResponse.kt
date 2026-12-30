package com.example.kevwatch.models

import kotlinx.serialization.Serializable

// response received from the API
// the object contains a list of vulnerabilities

// example JSON response:
// { "vulnerabilities": [ {...}, {...} ] }
@Serializable
data class KevResponse (
    val vulnerabilities: List<Vulnerability>
)