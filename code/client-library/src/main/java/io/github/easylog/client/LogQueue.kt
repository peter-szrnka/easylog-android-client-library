package io.github.easylog.client

import android.util.Log
import io.github.easylog.model.LogEntry
import java.util.Queue
import java.util.concurrent.ArrayBlockingQueue

/**
 * @author Peter Szrnka
 */
class LogQueue {

    companion object {
        private var QUEUE: Queue<LogEntry> = ArrayBlockingQueue(1000)

        fun add(message: LogEntry) {
            if (!QUEUE.offer(message)) {
                // Queue full - optionally drop oldest or log warning
                Log.w("EasyLog", "Queue full, dropping log entry")
            }
        }

        fun getQueue(): Queue<LogEntry> {
            return QUEUE
        }

        fun setQueueCapacity(newCapacity: Int) {
            QUEUE = ArrayBlockingQueue(newCapacity)
        }
    }
}