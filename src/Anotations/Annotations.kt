package Anotations

annotation class Annotations()

// File: Annotations.kt
@Target(AnnotationTarget.PROPERTY)
@Retention(AnnotationRetention.RUNTIME)
annotation class NotBlank(val message: String = "Field tidak boleh kosong")

@Target(AnnotationTarget.PROPERTY)
@Retention(AnnotationRetention.RUNTIME)
annotation class MinLength(val length: Int, val message: String = "Field terlalu pendek")

