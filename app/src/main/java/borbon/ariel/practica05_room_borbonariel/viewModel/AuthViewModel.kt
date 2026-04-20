package borbon.ariel.practica05_room_borbonariel.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import borbon.ariel.practica05_room_borbonariel.data.DataStoreManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AuthViewModel(private val dataStore: DataStoreManager) : ViewModel() {

    val isLoggedIn = dataStore.isLoggedFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        false
    )

    val userName = dataStore.userNameFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        ""
    )

    fun login(user: String, pass: String) {
        if (user == "admin" && pass == "1234") {
            viewModelScope.launch {
                dataStore.saveSession(user)
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            dataStore.logout()
        }
    }
}