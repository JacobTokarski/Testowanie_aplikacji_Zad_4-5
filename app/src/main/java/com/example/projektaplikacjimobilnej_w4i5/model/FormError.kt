package com.example.projektaplikacjimobilnej_w4i5.model

sealed class FormError {
    data object None : FormError()
    data object EmptyFirstName : FormError()
    data object EmptyLastName : FormError()
    data object InvalidBirthDate : FormError()
    data object InvalidPhone : FormError()
    data object InvalidEmail : FormError()
    data object EmptyAddress : FormError()

    fun asString(): String = when (this) {
        None -> ""
        EmptyFirstName -> "Podaj imię"
        EmptyLastName -> "Podaj nazwisko"
        InvalidBirthDate -> "Podaj poprawną datę (DD.MM.RRRR, nie z przyszłości)"
        InvalidPhone -> "Podaj poprawny numer (9–15 cyfr)"
        InvalidEmail -> "Podaj poprawny adres e-mail"
        EmptyAddress -> "Podaj adres"
    }
}