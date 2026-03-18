package com.example.sanriodex.ui.screens.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class LoginViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        if (!validateFields(email, password)) return

        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                auth.signInWithEmailAndPassword(email, password).await()
                onSuccess()
            } catch (e: FirebaseAuthInvalidUserException) {
                _error.value = "Usuario no existe 😢"
            } catch (e: FirebaseAuthInvalidCredentialsException) {
                _error.value = "Contraseña incorrecta ❌"
            } catch (e: Exception) {
                _error.value = "Error al iniciar sesión 💔"
            } finally {
                _loading.value = false
            }
        }
    }

    fun register(email: String, password: String, onSuccess: () -> Unit) {
        if (!validateFields(email, password)) return

        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                auth.createUserWithEmailAndPassword(email, password).await()
                onSuccess()
            } catch (e: FirebaseAuthUserCollisionException) {
                _error.value = "Este correo ya está registrado 📧"
            } catch (e: FirebaseAuthWeakPasswordException) {
                _error.value = "La contraseña es muy débil 🔒"
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al registrarse 💔"
            } finally {
                _loading.value = false
            }
        }
    }

    private fun validateFields(email: String, password: String): Boolean {
        if (email.isEmpty() || password.isEmpty()) {
            _error.value = "Completa todos los campos 💔"
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _error.value = "Correo inválido 😢"
            return false
        }
        if (password.length < 6) {
            _error.value = "Mínimo 6 caracteres 🔒"
            return false
        }
        return true
    }
}
