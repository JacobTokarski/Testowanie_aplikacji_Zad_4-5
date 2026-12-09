package com.example.projektaplikacjimobilnej_w4i5.ui.theme.views

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.projektaplikacjimobilnej_w4i5.model.FormError
import com.example.projektaplikacjimobilnej_w4i5.model.Person
import com.example.projektaplikacjimobilnej_w4i5.ui.theme.components.CustomTextField
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun AddPersonScreen(onSavePerson: (Person) -> Boolean) {
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var birthDate by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }

    var firstNameError by remember { mutableStateOf<FormError>(FormError.None) }
    var lastNameError by remember { mutableStateOf<FormError>(FormError.None) }
    var birthDateError by remember { mutableStateOf<FormError>(FormError.None) }
    var phoneError by remember { mutableStateOf<FormError>(FormError.None) }
    var emailError by remember { mutableStateOf<FormError>(FormError.None) }
    var addressError by remember { mutableStateOf<FormError>(FormError.None) }

    fun validateAndSave() {
        val fName = firstName.trim()
        val lName = lastName.trim()
        val bDate = birthDate.trim()
        val ph = phone.trim()
        val em = email.trim()
        val addr = address.trim()

        firstNameError = if (fName.isEmpty()) FormError.EmptyFirstName else FormError.None
        lastNameError = if (lName.isEmpty()) FormError.EmptyLastName else FormError.None
        birthDateError = if (!isValidBirthDate(bDate)) FormError.InvalidBirthDate else FormError.None
        phoneError = if (!isValidPhone(ph)) FormError.InvalidPhone else FormError.None
        emailError = if (!Patterns.EMAIL_ADDRESS.matcher(em).matches()) FormError.InvalidEmail else FormError.None
        addressError = if (addr.isEmpty()) FormError.EmptyAddress else FormError.None

        val isValid = listOf(
            firstNameError, lastNameError, birthDateError,
            phoneError, emailError, addressError
        ).all { it == FormError.None }

        if (isValid) {
            val saved = onSavePerson(
                Person(
                    firstName = fName,
                    lastName = lName,
                    birthDate = bDate,
                    phone = ph,
                    email = em,
                    address = addr
                )
            )
            if (saved) {
                firstName = ""
                lastName = ""
                birthDate = ""
                phone = ""
                email = ""
                address = ""
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        CustomTextField(
            value = firstName,
            onValueChange = { firstName = it; firstNameError = FormError.None },
            placeholder = "np. Jan",
            label = "Imię",
            error = firstNameError,
        )

        CustomTextField(
            value = lastName,
            onValueChange = { lastName = it; lastNameError = FormError.None },
            placeholder = "np. Kowalski",
            label = "Nazwisko",
            error = lastNameError,
        )

        CustomTextField(
            value = birthDate,
            onValueChange = { birthDate = it; birthDateError = FormError.None },
            placeholder = "np. 15.05.2020",
            label = "Data urodzenia (DD.MM.RRRR)",
            error = birthDateError,
        )

        CustomTextField(
            value = phone,
            onValueChange = { phone = it; phoneError = FormError.None },
            placeholder = "np. 123456789",
            label = "Numer telefonu",
            error = phoneError,
        )

        CustomTextField(
            value = email,
            onValueChange = { email = it; emailError = FormError.None },
            placeholder = "np. jan@domena.pl",
            label = "E-mail",
            error = emailError,
        )

        CustomTextField(
            value = address,
            onValueChange = { address = it; addressError = FormError.None },
            placeholder = "np. ul. Polna 1, Warszawa",
            label = "Adres",
            error = addressError,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { validateAndSave() },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Zapisz osobę")
        }
    }
}

private fun isValidBirthDate(dateStr: String): Boolean {
    if (!Regex("""^\d{2}\.\d{2}\.\d{4}$""").matches(dateStr)) return false
    val sdf = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).apply {
        isLenient = false
    }
    return try {
        val parsedDate = sdf.parse(dateStr) ?: return false
        val now = Date()
        val minCal = Calendar.getInstance().apply { set(1900, Calendar.JANUARY, 1, 0, 0, 0) }
        !parsedDate.after(now) && !parsedDate.before(minCal.time)
    } catch (e: Exception) {
        false
    }
}

private fun isValidPhone(phone: String): Boolean {
    val cleaned = phone.replace(Regex("""[\s\-()]"""), "")
    return Regex("""^\+?\d{9,15}$""").matches(cleaned)
}