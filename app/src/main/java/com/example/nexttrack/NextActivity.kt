package com.example.nexttrack

import android.app.Activity
import android.media.AudioManager
import android.os.Bundle
import android.view.KeyEvent

class NextActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val am = getSystemService(AUDIO_SERVICE) as AudioManager
        val sp = getSharedPreferences("state", MODE_PRIVATE)
        val now = System.currentTimeMillis()
        val lastCall = sp.getLong("lastCall", 0L)
        sp.edit().putLong("lastCall", now).apply()

        when {
            // Mở trùng trong thời gian rất ngắn: bỏ qua
            now - lastCall < DEBOUNCE_MS -> {}
            // Nhạc đang tạm dừng: phát
            !am.isMusicActive -> MediaKeys.send(this, KeyEvent.KEYCODE_MEDIA_PLAY)
            // Đang phát: bài tiếp
            else -> MediaKeys.send(this, KeyEvent.KEYCODE_MEDIA_NEXT)
        }
        finish()
        overridePendingTransition(0, 0)
    }

    companion object {
        const val DEBOUNCE_MS = 400L
    }
}
