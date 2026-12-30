package com.example.kevwatch.models

// response received from the API
// the object contains a list of vulnerabilities

// example JSON response:
// { "vulnerabilities": [ {...}, {...} ] }
data class KevResponse (
    val vulnerabilities: List<Vulnerability>
)