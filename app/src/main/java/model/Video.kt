package com.example.muthiazhafira_2467051025_b_utptam.Model

import com.example.muthiazhafira_2467051025_b_utptam.R

data class Video(
    val id: String,
    val title: String,
    val channelName: String,
    val views: String,
    val duration: String,
    val imageRes: Int
)

object VideoSource {
    val dummyVideos = listOf(
        Video (id= "1", title = "Pohon Benci Kamu...", channelName = "Windah Barusadar", views = "102K x ditonton", duration = "12.30", R.drawable.windah),
        Video (id= "2", title = "Lets Learn Kotlin!!!", channelName = "wasawho", views = "55K x ditonton", duration = "24.10", R.drawable.wasa),
        Video (id= "3", title = "Penjelasan dr. tirta tentang doon scrooling dan syaraf terjepit", channelName = "MALAKA", views = "1M x ditonton", duration = "22.30", R.drawable.tirta),
        Video (id= "4", title = "Ayo bersih bersih lautt!", channelName = "MiawAug", views = "120K x ditonton", duration = "45.00", R.drawable.miawaug),
        Video (id= "5", title = "JUJUR GUA GA KUAT", channelName = "Mamank Kuliner", views = "89K x ditonton", duration = "16.20", R.drawable.mamank),


    )
    val historyVideos = listOf(
        Video (id= "6", title ="Lagu Santai saat Ngoding", channelName = "Lofi Girl", views = "2M x ditonton", duration = "2:00:00", imageRes = R.drawable.lofi),
        Video (id= "7", title = "Budget Keyboard", channelName = "Tech Review", views = "500K x ditonton", duration = "10.00", imageRes = R.drawable.keyboard),
    )
}