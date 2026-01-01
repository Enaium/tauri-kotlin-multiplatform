package cn.enaium.tauri

import kotlin.js.Promise

@OptIn(ExperimentalWasmJsInterop::class)
fun greet(name: String): Promise<JsString> = js("window.__TAURI__.core.invoke('greet', { name })")