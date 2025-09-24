package com.sdk.melody.data.modes

import android.annotation.SuppressLint
import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "songs")
@Parcelize
data class Song(
    @PrimaryKey
    val id: Long,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val path: String,
    val albumArt: String? = null,
    val size: Long,
    val dateAdded: Long,
    val dateModified: Long,
    val mimeType: String,
    val isPlaying: Boolean = false,
    val isFavorite: Boolean = false,
    val playCount: Int = 0,
    val lastPlayedTime: Long = 0L
) : Parcelable {

    @SuppressLint("DefaultLocale")
    fun getDurationString(): String {
        val minutes = (duration / 1000) / 60
        val seconds = (duration / 1000) % 60
        return String.format("%02d:%02d", minutes, seconds)
    }

    fun getSizeString(): String {
        val sizeInMB = size / (1024 * 1024)
        return if (sizeInMB < 1) {
            "${size / 1024} KB"
        } else {
            "$sizeInMB MB"
        }
    }

    fun getDisplayArtist(): String {
        return if (artist.isBlank() || artist == "<unknown>") {
            "Unknown Artist"
        } else {
            artist
        }
    }

    fun getDisplayAlbum(): String {
        return if (album.isBlank() || album == "<unknown>") {
            "Unknown Album"
        } else {
            album
        }
    }
}