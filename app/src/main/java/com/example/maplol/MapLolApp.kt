package com.example.maplol

import android.app.Application
import android.util.Log
import com.yandex.mapkit.MapKitFactory


class MapLolApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val apiKey = KeyFileReader.read(this)

        if (apiKey.isBlank()) {
            Log.e("MapLolApp", "Ключ не найден в assets/maplol_key.txt")
        } else {
            MapKitFactory.setApiKey(apiKey)
        }

        MapKitFactory.initialize(this)
    }
}