package com.isha.muzzchat

import android.app.Application
import com.isha.muzzchat.di.AppContainer

class MuzzChatApplication : Application() {

    val container: AppContainer by lazy { AppContainer(this) }
}
