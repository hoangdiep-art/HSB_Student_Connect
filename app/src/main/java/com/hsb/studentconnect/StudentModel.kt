package com.hsb.studentconnect

data class StudentModel(
    val name: String,
    val className: String,
    val skills: List<String>,
    val achievement: String
)