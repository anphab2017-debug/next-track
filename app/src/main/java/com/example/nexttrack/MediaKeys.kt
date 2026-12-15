package com.example.nexttrack

import android.content.Context
import android.media.AudioManager
import android.view.KeyEvent

object MediaKeys {
    // Nhấn hai lần = bài tiếp, nhấn giữ = bài trước.
    // Muốn nhấn giữ thành phát/tạm dừng, đổi thành KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE
    const val LONG_PRESS_KEY = KeyEvent.KEYCODE_MEDIA_PREVIOUS

    fun send(ctx: Context, code: Int) {
        val am = ctx.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        am.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, code))
        am.dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, code))
    }
}
