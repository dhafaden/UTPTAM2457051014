package com.example.utptam2457051014

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utptam2457051014.model.Playlist
import com.example.utptam2457051014.model.Video
import com.example.utptam2457051014.model.VideoSource
import com.example.utptam2457051014.ui.theme.UTPTAM2457051014Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UTPTAM2457051014Theme {
                YouTamApp()
            }
        }
    }
}

enum class Screen {
    Home, Collection, Detail
}

@Composable
fun YouTamApp() {
    var currentScreen by remember { mutableStateOf(Screen.Home) }
    var selectedVideo by remember { mutableStateOf<Video?>(null) }

    BackHandler(enabled = currentScreen == Screen.Detail) {
        currentScreen = Screen.Home
    }

    Scaffold(
        bottomBar = {
            if (currentScreen != Screen.Detail) {
                YouTamBottomBar(
                    currentScreen = currentScreen,
                    onScreenSelected = { currentScreen = it }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                Screen.Home -> HomeScreen(onVideoClick = {
                    selectedVideo = it
                    currentScreen = Screen.Detail
                })
                Screen.Collection -> CollectionScreen()
                Screen.Detail -> selectedVideo?.let {
                    VideoDetailScreen(video = it, onBack = { currentScreen = Screen.Home })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YouTamTopBar() {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("YouTAM", fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
fun HomeScreen(onVideoClick: (Video) -> Unit) {
    Column {
        YouTamTopBar()
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(VideoSource.dummyVideos) { video ->
                VideoItem(video = video, onClick = { onVideoClick(video) })
            }
        }
    }
}

@Composable
fun VideoItem(video: Video, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(bottom = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
            Image(
                painter = painterResource(id = video.ImageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Surface(
                color = Color.Black.copy(alpha = 0.7f),
                modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = video.duration,
                    color = Color.White,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }
        }
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(video.title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, maxLines = 2)
                Text(
                    "${video.channelName} • ${video.views}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun VideoDetailScreen(video: Video, onBack: () -> Unit) {
    var isLiked by remember { mutableStateOf(false) }
    
    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxWidth().height(250.dp)) {
            Image(
                painter = painterResource(id = video.ImageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            IconButton(
                onClick = onBack,
                modifier = Modifier.padding(16.dp).background(Color.Black.copy(0.3f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Icon(
                Icons.Default.PlayArrow,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(64.dp).align(Alignment.Center)
            )
        }
        Column(modifier = Modifier.padding(16.dp)) {
            Text(video.title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(video.views, fontSize = 14.sp, color = Color.Gray)
            
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                ActionButton(
                    icon = Icons.Default.ThumbUp, 
                    label = "Suka",
                    tint = if (isLiked) Color(0xFFE64A19) else LocalContentColor.current,
                    onClick = { isLiked = !isLiked }
                )
                ActionButton(icon = Icons.Default.Share, label = "Bagikan")
            }
            
            HorizontalDivider()
            
            Row(
                modifier = Modifier.padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.AccountCircle, null, modifier = Modifier.size(40.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(video.channelName, fontWeight = FontWeight.Bold)
                    Text(video.subscribers, fontSize = 12.sp, color = Color.Gray)
                }
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE64A19)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("Subscribe", color = Color.White)
                }
            }
        }
    }
}

@Composable
fun ActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector, 
    label: String,
    tint: Color = LocalContentColor.current,
    onClick: () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(icon, contentDescription = null, tint = tint)
        Text(label, fontSize = 12.sp, color = tint)
    }
}

@Composable
fun CollectionScreen() {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AccountCircle, null, modifier = Modifier.size(64.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Dhafa Denis A", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(
                        "@2457051014 • Lihat channel",
                        fontSize = 14.sp,
                        color = Color(0xFFE64A19)
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("Riwayat", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(VideoSource.historyVideos) { video ->
                    HistoryItem(video)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(16.dp))
            Text("Daftar Putar (Playlist)", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
        items(VideoSource.playlists) { playlist ->
            PlaylistItem(playlist)
        }
    }
}

@Composable
fun HistoryItem(video: Video) {
    Column(modifier = Modifier.width(160.dp)) {
        Image(
            painter = painterResource(id = video.ImageRes),
            contentDescription = null,
            modifier = Modifier.height(90.dp).fillMaxWidth().clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
        Text(video.title, maxLines = 2, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
        Text(video.channelName, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun PlaylistItem(playlist: Playlist) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(50.dp).background(Color.DarkGray, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.AutoMirrored.Filled.List, null, tint = Color.White)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(playlist.name, fontWeight = FontWeight.Medium)
            Text(playlist.videoCount, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun YouTamBottomBar(currentScreen: Screen, onScreenSelected: (Screen) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = currentScreen == Screen.Home,
            onClick = { onScreenSelected(Screen.Home) },
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Beranda") }
        )
        NavigationBarItem(
            selected = currentScreen == Screen.Collection,
            onClick = { onScreenSelected(Screen.Collection) },
            icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
            label = { Text("Koleksi") }
        )
    }
}
