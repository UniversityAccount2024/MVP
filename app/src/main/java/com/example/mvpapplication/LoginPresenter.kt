package com.example.mvpapplication

import com.example.revision.LoginModel

interface LoginPresenterInterface {
    fun onLoginBtnClicked(username: String, password: String)
}

class LoginPresenter(private val view: LoginView) : LoginPresenterInterface {
    private val model = LoginModel()
    override fun onLoginBtnClicked(username: String, password: String) {
        if (model.validateCredentials(username, password)) {
            view.showSuccessMessage()
        } else {
            view.showErrorMessage()
        }
    }
}
