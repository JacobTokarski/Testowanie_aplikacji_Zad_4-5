package com.example.projektaplikacjimobilnej_w4i5.ui.theme.views

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import com.example.projektaplikacjimobilnej_w4i5.R
import com.example.projektaplikacjimobilnej_w4i5.model.DatabaseModel
import kotlinx.coroutines.launch

enum class Screen(val title: String) {
    HOME("Dane osobowe"),
    ADD("Dodaj osobę"),
    LIST("Lista osób"),
    DELETE("Usuń osobę")
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonalDataApp() {
    val context = LocalContext.current
    val dbHelper = remember { DatabaseModel(context.applicationContext) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val backStack = rememberSaveable(
        saver = listSaver(
            save = { list -> list.map { it.name } },
            restore = { saved -> saved.map { Screen.valueOf(it) }.toMutableStateList() }
        )
    ) { mutableStateListOf(Screen.HOME) }

    val currentScreen = backStack.lastOrNull() ?: Screen.HOME
    var people by remember { mutableStateOf(dbHelper.getAllPeople()) }

    fun navigateTo(screen: Screen) {
        if (backStack.lastOrNull() != screen) {
            backStack.add(screen)
        }
    }

    fun goBack() {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        }
    }

    BackHandler(enabled = backStack.size > 1) {
        goBack()
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(currentScreen.title) },
                navigationIcon = {
                    if (backStack.size > 1) {
                        IconButton(onClick = { goBack() }) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.ic_back),
                                contentDescription = "Wstecz"
                            )
                        }
                    }
                }
            )
        },

        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentScreen == Screen.ADD,
                    onClick = { navigateTo(Screen.ADD) },
                    icon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_add),
                            contentDescription = "Dodaj osobę"
                        )
                    },
                    label = {
                        Text(
                            text = "Dodaj osobę"
                        )
                    }
                )
                NavigationBarItem(
                    selected = currentScreen == Screen.LIST,
                    onClick = {
                        people = dbHelper.getAllPeople()
                        navigateTo(Screen.LIST)
                    },
                    icon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_list),
                            contentDescription = "Lista danych"
                        )
                    },
                    label = {
                        Text(
                            text = "Lista danych"
                        )
                    }
                )
                NavigationBarItem(
                    selected = currentScreen == Screen.DELETE,
                    onClick = {
                        people = dbHelper.getAllPeople()
                        navigateTo(Screen.DELETE)
                    },
                    icon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_delete),
                            contentDescription = "Usuń osobę"
                        )
                    },
                    label = {
                        Text(
                            text = "Usuń osobę"
                        )
                    }
                )
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {

                Screen.HOME -> HomeScreen(
                    onAddClick = { navigateTo(Screen.ADD) },
                    onListClick = {
                        people = dbHelper.getAllPeople()
                        navigateTo(Screen.LIST)
                    },
                    onDeleteClick = {
                        people = dbHelper.getAllPeople()
                        navigateTo(Screen.DELETE)
                    }
                )

                Screen.ADD -> AddPersonScreen(
                    onSavePerson = { person ->
                        val insertedId = dbHelper.addPerson(person)
                        if (insertedId != -1L) {
                            people = dbHelper.getAllPeople()
                            scope.launch {
                                snackbarHostState.showSnackbar("Dodano osobę: ${person.firstName} ${person.lastName}")
                            }
                            true
                        } else {
                            scope.launch {
                                snackbarHostState.showSnackbar("Błąd podczas zapisu do bazy")
                            }
                            false
                        }
                    }
                )

                Screen.LIST -> ListPeopleScreen(people = people)

                Screen.DELETE -> DeletePersonScreen(
                    people = people,
                    onDeletePerson = { person ->
                        dbHelper.deletePerson(person.id)
                        people = dbHelper.getAllPeople()
                        scope.launch {
                            snackbarHostState.showSnackbar("Usunięto: ${person.firstName} ${person.lastName}")
                        }
                    }
                )
            }
        }
    }
}