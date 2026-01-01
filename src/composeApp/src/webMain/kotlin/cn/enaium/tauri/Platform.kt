package cn.enaium.tauri

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform