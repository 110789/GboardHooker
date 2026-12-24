package io.github.a110789.gboardhooker.hook

import de.robv.android.xposed.XposedBridge

/**
 * 统一的日志出口。
 *
 * 正常运行的调试/常规信息保持静默，避免刷屏 LSPosed 日志；
 * 仅在发生警告或异常时写入 [XposedBridge.log]，方便后续版本失效时直接定位。
 */
internal object Log {
    private const val TAG = "[GboardHooker]"

    fun d(msg: String) {}
    fun i(msg: String) {}
    fun w(msg: String) = XposedBridge.log("$TAG W $msg")
    fun e(msg: String, t: Throwable? = null) {
        XposedBridge.log("$TAG E $msg")
        if (t != null) XposedBridge.log(t)
    }
}
