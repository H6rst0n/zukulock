package com.tiendnm.zukulock

import android.content.Context
import android.content.pm.PackageManager
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.KeyEvent
import android.widget.Toast
import rikka.shizuku.Shizuku
import rikka.shizuku.ShizukuRemoteProcess
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread

object ShizukuHelper {
    private val main = Handler(Looper.getMainLooper())
    // Both Android entry points call sleep on the main thread.
    private val waiting = mutableListOf<() -> Unit>()

    fun sleep(context: Context, allowPermissionPrompt: Boolean, finished: () -> Unit = {}) {
        waiting.add(finished)
        if (waiting.size > 1) return

        thread(name = "ZukuLock-sleep") {
            val message = try {
                performSleep(allowPermissionPrompt)
            } catch (error: Exception) {
                Log.w("ZukuLock", "Sleep request failed", error)
                R.string.sleep_failed
            }
            main.post {
                if (message != null) Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                val callbacks = waiting.toList()
                waiting.clear()
                callbacks.forEach { it() }
            }
        }
    }

    private fun performSleep(allowPermissionPrompt: Boolean): Int? {
        if (!awaitBinder()) return R.string.start_shizuku
        if (Shizuku.isPreV11()) return R.string.update_shizuku
        if (Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            if (Shizuku.shouldShowRequestPermissionRationale()) return R.string.grant_in_manager
            if (!allowPermissionPrompt) return R.string.open_from_launcher
            Shizuku.requestPermission(1)
            return R.string.tap_after_grant
        }

        // Keep upstream's Shizuku transport, with a fixed sleep-only command.
        val method = Shizuku::class.java.getDeclaredMethod(
            "newProcess", Array<String>::class.java, Array<String>::class.java, String::class.java
        )
        method.isAccessible = true
        val command = arrayOf("/system/bin/input", "keyevent", KeyEvent.KEYCODE_SLEEP.toString())
        val process = method.invoke(null, command, null, null) as ShizukuRemoteProcess
        return try {
            if (process.waitFor() == 0) null else R.string.sleep_failed
        } finally {
            process.destroy()
        }
    }

    private fun awaitBinder(): Boolean {
        if (Shizuku.pingBinder()) return true
        // On a cold start the provider may receive its binder after the click.
        val ready = CountDownLatch(1)
        val listener = Shizuku.OnBinderReceivedListener { ready.countDown() }
        Shizuku.addBinderReceivedListenerSticky(listener)
        return try {
            ready.await(2, TimeUnit.SECONDS) && Shizuku.pingBinder()
        } finally {
            Shizuku.removeBinderReceivedListener(listener)
        }
    }
}
