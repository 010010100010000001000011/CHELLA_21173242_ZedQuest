package com.example.zedquest

import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.os.IBinder
import android.util.Log

class MusicService : Service() {
    private var mediaPlayer: MediaPlayer? = null
    private val TAG = "MusicService"

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "MusicService onCreate")
        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.background_music)
            if (mediaPlayer != null) {
                mediaPlayer?.isLooping = true
                mediaPlayer?.setVolume(0.5f, 0.5f)
                Log.d(TAG, "MediaPlayer created successfully")
            } else {
                Log.e(TAG, "Failed to create MediaPlayer - check if background_music.mp3 exists in res/raw")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error creating MediaPlayer: ${e.message}")
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "MusicService onStartCommand")
        if (mediaPlayer != null && !mediaPlayer!!.isPlaying) {
            mediaPlayer?.start()
            Log.d(TAG, "Music started")
        }
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "MusicService onDestroy")
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
