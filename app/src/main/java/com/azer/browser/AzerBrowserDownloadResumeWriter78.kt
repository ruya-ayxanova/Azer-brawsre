package com.azer.browser

import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

class AzerBrowserDownloadResumeWriter78 {

    fun write(
        input: InputStream,
        file: File,
        append: Boolean,
        state: AzerBrowserDownloadResumeState78,
        bufferSize: Int,
        onProgress: (Long) -> Unit
    ): Long {

        var total = if (append) file.length() else 0L

        FileOutputStream(file, append).use { output ->

            val buffer = ByteArray(bufferSize)

            while (true) {

                if (state.isCancelled()) {
                    throw InterruptedException("Cancelled")
                }

                while (state.isPaused() && !state.isCancelled()) {
                    output.flush()
                    Thread.sleep(200)
                }

                if (state.isCancelled()) {
                    throw InterruptedException("Cancelled")
                }

                val count = input.read(buffer)

                if (count < 0) break

                output.write(buffer, 0, count)

                total += count
                state.downloadedBytes = total

                onProgress(total)
            }

            output.flush()
        }

        return total
    }
}
