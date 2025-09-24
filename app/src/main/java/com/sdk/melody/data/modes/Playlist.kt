package com.sdk.melody.data.modes

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "playlists")
@Parcelize
data class Playlist(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val modifiedAt: Long = System.currentTimeMillis(),
    val songCount: Int = 0,
    val totalDuration: Long = 0,
    val coverArt: String? = null,
    val isSystemPlaylist: Boolean = false
) : Parcelable {

    fun getTotalDurationString(): String {
        val hours = totalDuration / (1000 * 60 * 60)
        val minutes = (totalDuration / (1000 * 60)) % 60

        return when {
            hours > 0 -> "${hours}h ${minutes}m"
            minutes > 0 -> "${minutes}m"
            else -> "0m"
        }
    }

    fun getSongCountString(): String {
        return when (songCount) {
            0 -> "No songs"
            1 -> "1 song"
            else -> "$songCount songs"
        }
    }

    companion object {
        // System playlists
        const val RECENTLY_PLAYED_ID = -1L
        const val MOST_PLAYED_ID = -2L
        const val RECENTLY_ADDED_ID = -3L
        const val FAVORITES_ID = -4L

        fun getRecentlyPlayedPlaylist() = Playlist(
            id = RECENTLY_PLAYED_ID,
            name = "Recently Played",
            description = "Your recently played songs",
            isSystemPlaylist = true
        )

        fun getMostPlayedPlaylist() = Playlist(
            id = MOST_PLAYED_ID,
            name = "Most Played",
            description = "Your most played songs",
            isSystemPlaylist = true
        )

        fun getRecentlyAddedPlaylist() = Playlist(
            id = RECENTLY_ADDED_ID,
            name = "Recently Added",
            description = "Recently added songs to your library",
            isSystemPlaylist = true
        )

        fun getFavoritesPlaylist() = Playlist(
            id = FAVORITES_ID,
            name = "Favorites",
            description = "Your favorite songs",
            isSystemPlaylist = true
        )
    }
}

@Entity(
    tableName = "playlist_songs",
    primaryKeys = ["playlistId", "songId"]
)
data class PlaylistSongCrossRef(
    val playlistId: Long,
    val songId: Long,
    val addedAt: Long = System.currentTimeMillis(),
    val order: Int = 0
)

data class PlaylistWithSongs(
    val playlist: Playlist,
    val songs: List<Song>
)