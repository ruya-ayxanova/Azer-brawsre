package com.azer.browser

import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

class AzerBrowserDownloadEngineFileWriter77 {

    fun write(
        input: InputStream,
        file: File,
        task: AzerBrowserDownloadEngineTask77,
        bufferSize: Int,
        onProgress: (Long) -> Unit
    ): Long {

        var total = 0L

        FileOutputStream(file, false).use { output ->

            val buffer = ByteArray(bufferSize)

            while (true) {

                if (task.isCancelled()) {
                    throw InterruptedException("Download cancelled")
                }

                while (task.isPaused() && !task.isCancelled()) {
                    Thread.sleep(150)
                }

                if (task.isCancelled()) {
                    throw InterruptedException("Download cancelled")
                }

                val count = input.read(buffer)

                if (count == -1) break

                output.write(buffer, 0, count)

                total += count

                task.downloadedBytes = total

                onProgress(total)
            }

            output.flush()
        }

        return total
    }
}
