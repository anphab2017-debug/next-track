package com.example.nexttrack

import android.app.Activity
import android.os.Bundle
import android.view.KeyEvent

class NextActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MediaKeys.send(this, KeyEvent.KEYCODE_MEDIA_NEXT)
        finish()
        overridePendingTransition(0, 0)
    }
}
