package com.ideasprojects.caesar_londono_20250809.ui.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor() : ViewModel() {

    // Evento para la navegación
    private val _navigateToLogin = MutableSharedFlow<Unit>()
    val navigateToLogin = _navigateToLogin.asSharedFlow()

    // Estados para los campos de texto
    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()
    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()
    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()
    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword = _confirmPassword.asStateFlow()

    // Estados para los errores de validación
    private val _nameError = MutableStateFlow<String?>(null)
    val nameError = _nameError.asStateFlow()
    private val _emailError = MutableStateFlow<String?>(null)
    val emailError = _emailError.asStateFlow()
    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError = _passwordError.asStateFlow()
    private val _confirmPasswordError = MutableStateFlow<String?>(null)
    val confirmPasswordError = _confirmPasswordError.asStateFlow()


    fun onNameChange(newName: String) {
        _name.value = newName
        _nameError.value = null
    }

    fun onEmailChange(newEmail: String) {
        _email.value = newEmail
        _emailError.value = null
    }

    fun onPasswordChange(newPassword: String) {
        _password.value = newPassword
        _passwordError.value = null
    }

    fun onConfirmPasswordChange(newConfirmPassword: String) {
        _confirmPassword.value = newConfirmPassword
        _confirmPasswordError.value = null
    }

    fun onRegisterClick() {
        if (validate()) {
            // TODO: Lógica de registro real (ej. llamar a un caso de uso)
            println("Registro exitoso para: ${_email.value}")
            viewModelScope.launch {
                _navigateToLogin.emit(Unit)
            }
        }
    }

    private fun validate(): Boolean {
        var isValid = true

        if (_name.value.isBlank()) {
            _nameError.value = "El nombre no puede estar vacío"
            isValid = false
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(_email.value).matches()) {
            _emailError.value = "El formato del correo no es válido"
            isValid = false
        }

        if (_password.value.length < 6) {
            _passwordError.value = "La contraseña debe tener al menos 6 caracteres"
            isValid = false
        }

        if (_password.value != _confirmPassword.value) {
            _confirmPasswordError.value = "Las contraseñas no coinciden"
            isValid = false
        }

        return isValid
    }
}
