package com.example.utptam2457051014.model

import com.example.utptam2457051014.R

data class Video(
    val id: String,
    val title: String,
    val channelName: String,
    val views: String,
    val duration: String,
    val ImageRes: Int,
    val subscribers: String = "1.5M Subscriber"
)

data class Playlist(
    val name: String,
    val videoCount: String
)

object VideoSource {
    val dummyVideos = listOf(
        Video("1", "Pohon Benci Kamu....", "Windah Basudara", "102K x ditonton", "12:30", R.drawable.windah),
        Video("2", "Lets Learn Kotlin!!!", "wasawho", "55K x ditonton", "24:10", R.drawable.wasa),
        Video("3", "Penjelasan dr. tirta tentang doom scrolling dan syaraf terjepit", "MALAKA", "1M x ditonton", "08:15", R.drawable.tirta),
        Video("4", "Ayo bersih bersih lautt!", "MiawAug", "120K x ditonton", "45:00", R.drawable.miawaug),
        Video("5", "SAMYANG TERPEDAS!! GILA BANGET!", "Mamank Kuliner", "89K x ditonton", "16:20", R.drawable.mamank)
    )

    val historyVideos = listOf(
        Video("6", "Lagu Santai saat Ngoding", "", "", "", R.drawable.lofi),
        Video("7", "Budget Keyboard", "", "", "", R.drawable.keyboard)
    )

    val playlists = listOf(
        Playlist("Playlist Kuliah 1", "3 video"),
        Playlist("Playlist Kuliah 2", "6 video"),
        Playlist("Playlist Kuliah 3", "9 video"),
        Playlist("Playlist Kuliah 4", "12 video"),
        Playlist("Playlist Kuliah 5", "15 video")
    )
}
