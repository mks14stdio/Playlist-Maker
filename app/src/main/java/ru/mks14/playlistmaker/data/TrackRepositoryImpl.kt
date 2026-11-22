package ru.mks14.playlistmaker.data

import kotlinx.coroutines.delay
import ru.mks14.playlistmaker.data.dto.TrackDTO
import ru.mks14.playlistmaker.data.dto.TracksSearchRequest
import ru.mks14.playlistmaker.data.dto.TracksSearchResponse
import ru.mks14.playlistmaker.data.network.NetworkClient
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track
import kotlin.time.Duration.Companion.seconds

class TrackRepositoryImpl(
    private val networkClient: NetworkClient
) : TrackRepository {

    val tracksDto = listOf<TrackDTO>(
        TrackDTO(1, "Yesterday (Remastered 2009)", "The Beatles", 125000L, "", false),
        TrackDTO(2, "Here Comes The Sun (Remastered...)", "The Beatles", 187000L, "", false),
        TrackDTO(3, "No Reply", "The Beatles", 152000L, "", false),
        TrackDTO(4, "Let It Be", "The Beatles", 243000L, "", false),
        TrackDTO(5, "Girl", "The Beatles", 138000L, "", false),
        TrackDTO(6, "Michelle", "The Beatles", 167000L, "", false),
        TrackDTO(7, "Eleanor Rigby", "The Beatles", 198000L, "", false),
        TrackDTO(8, "Come Together", "The Beatles", 259000L, "", false)
    )


    override suspend fun searchTracks(expression: String): List<Track> {
        delay(3.seconds)

        return tracksDto.filter { track ->
            track.trackName.contains(expression, ignoreCase = true) ||
                    track.artistName.contains(expression, ignoreCase = true)
        }.map { trackDTO ->
            val seconds = trackDTO.trackTimeMillis / 1000
            val minutes = seconds / 60
            val trackTime = "%02d:%02d".format(minutes, seconds % 60)
            Track(trackDTO.id, trackDTO.trackName, trackDTO.artistName, trackTime, trackDTO.image, trackDTO.favorite)
        }
    }


}