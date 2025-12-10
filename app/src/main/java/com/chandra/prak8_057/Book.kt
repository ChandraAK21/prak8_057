package com.chandra.prak8_057

data class Book(
	var id: String? = null,
	val title: String? = null,
	val description: String? = null,
	val releaseDate: String? = null,
	var isCompleted: Boolean = false
)
