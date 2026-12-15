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
        val lastNext = sp.getLong("lastNext", 0L)

        when {
            // Vừa qua bài tiếp chưa tới WINDOW_MS: quay lại bài trước
            now - lastNext < WINDOW_MS -> {
                MediaKeys.send(this, KeyEvent.KEYCODE_MEDIA_PREVIOUS)
                sp.edit().putLong("lastNext", 0L).apply()
            }
            // Nhạc đang tạm dừng: phát
            !am.isMusicActive -> {
                MediaKeys.send(this, KeyEvent.KEYCODE_MEDIA_PLAY)
                sp.edit().putLong("lastNext", 0L).apply()
            }
            // Đang phát: bài tiếp
            else -> {
                MediaKeys.send(this, KeyEvent.KEYCODE_MEDIA_NEXT)
                sp.edit().putLong("lastNext", now).apply()
            }
        }
        finish()
        overridePendingTransition(0, 0)
    }

    companion object {
        const val WINDOW_MS = 3000L
    }
}
