package com.example.androidautohelloworld

import androidx.car.app.CarAppService
import androidx.car.app.Session
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Template
import androidx.car.app.validation.HostValidator

class HelloCarAppService : CarAppService() {
    override fun createHostValidator(): HostValidator {
        return HostValidator.ALLOW_ALL_HOSTS_VALIDATOR
    }

    override fun onCreateSession(): Session {
        return object : Session() {
            override fun onCreateScreen(intent: android.content.Intent) =
                object : androidx.car.app.Screen(carContext) {
                    override fun onGetTemplate(): Template {
                        return MessageTemplate.Builder("Hello World fra Android Auto!")
                            .setTitle("Hello Auto")
                            .build()
                    }
                }
        }
    }
}
