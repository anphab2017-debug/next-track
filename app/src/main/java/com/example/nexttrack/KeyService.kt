package com.example.nexttrack

import android.accessibilityservice.AccessibilityService
import android.media.AudioManager
import android.os.Handler
import android.os.Looper
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent

class KeyService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var handling = false
    private var longFired = false
    private var current = 0

    private val fire = Runnable {
        longFired = true
        MediaKeys.send(
            this,
            if (current == KeyEvent.KEYCODE_VOLUME_UP) KeyEvent.KEYCODE_MEDIA_NEXT
            else KeyEvent.KEYCODE_MEDIA_PREVIOUS
        )
    }

    override fun onKeyEvent(e: KeyEvent): Boolean {
        val code = e.keyCode
        if (code != KeyEvent.KEYCODE_VOLUME_UP && code != KeyEvent.KEYCODE_VOLUME_DOWN) return false
        val am = getSystemService(AUDIO_SERVICE) as AudioManager

        if (e.action == KeyEvent.ACTION_DOWN) {
            if (e.repeatCount == 0) {
                handling = am.isMusicActive
                if (!handling) return false
                longFired = false
                current = code
                handler.postDelayed(fire, 500)
            }
            return handling
        }
        if (e.action == KeyEvent.ACTION_UP) {
            if (!handling) return false
            handler.removeCallbacks(fire)
            handling = false
            if (!longFired) {
                am.adjustStreamVolume(
                    AudioManager.STREAM_MUSIC,
                    if (code == KeyEvent.KEYCODE_VOLUME_UP) AudioManager.ADJUST_RAISE
                    else AudioManager.ADJUST_LOWER,
                    AudioManager.FLAG_SHOW_UI
                )
            }
            return true
        }
        return false
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}
}
