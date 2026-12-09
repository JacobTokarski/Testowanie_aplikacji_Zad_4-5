package com.example.projektaplikacjimobilnej_w4i5.ui.theme.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projektaplikacjimobilnej_w4i5.R
import com.example.projektaplikacjimobilnej_w4i5.model.Person

@Composable
fun DeletePersonScreen(
    people: List<Person>,
    onDeletePerson: (Person) -> Unit
) {
    var personToDelete by remember { mutableStateOf<Person?>(null) }

    if (people.isEmpty()) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Brak osób do usunięcia.",
                style = MaterialTheme.typography.bodyLarge)
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(people, key = { it.id }) { person ->
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {

                        Text(
                            text = "${person.firstName} ${person.lastName}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = person.email,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    IconButton(onClick = { personToDelete = person }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_delete_person),
                            contentDescription = "Usuń ${person.firstName}",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }

    personToDelete?.let { target ->

        AlertDialog(
            onDismissRequest = { personToDelete = null },

            title = {
                Text(
                    text = "Potwierdź usunięcie"
                )
            },

            text = {
                Text(
                    text = "Czy na pewno chcesz usunąć rekord: ${target.firstName} ${target.lastName}?"
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        onDeletePerson(target)
                        personToDelete = null
                    }
                ) {
                    Text(
                        text = "Usuń",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },

            dismissButton = {
                TextButton(
                    onClick = { personToDelete = null })
                {
                    Text(
                        text = "Anuluj"
                    )
                }
            }
        )
    }
}