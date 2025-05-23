package com.tapbi.spark.basejetpackcompose.utils

import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.common.Constant
import java.io.BufferedOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.net.URL
import java.util.zip.ZipFile

object ZipUtils {

    private const val BUFFER_SIZE = 4096

    fun downloadZip(url: String): Boolean {
        val basePath =
            App.instance.filesDir.toString() + File.separator + Constant.FILE_THEME_STORAGE
        val folder = File(basePath)
        if (!folder.exists()) folder.mkdirs()
        val strings = url.split("/").dropLastWhile { it.isEmpty() }

        try {
            val u = URL(url)
            val conn = u.openConnection()
            val contentLength = conn.contentLength

            val stream = DataInputStream(conn.getInputStream())

            val buffer = ByteArray(contentLength)
            stream.readFully(buffer)
            stream.close()

            val desFile = File(basePath + File.separator + strings[strings.size - 1])
            val fos = DataOutputStream(FileOutputStream(desFile))
            fos.write(buffer)
            fos.flush()
            fos.close()
            unzip(desFile, basePath)
            desFile.delete()
        } catch (e: FileNotFoundException) {
            return false
        } catch (e: IOException) {
            val f = File(basePath + File.separator + strings[strings.size - 1])
            if (f.exists()) f.delete()
            return false
        }

        return true
    }

    private fun unzip(zipFilePath: File, destDirectory: String) {
        File(destDirectory).run {
            if (!exists()) {
                mkdirs()
            }
        }

        ZipFile(zipFilePath).use { zip ->

            zip.entries().asSequence().forEach { entry ->

                zip.getInputStream(entry).use { input ->


                    val filePath = destDirectory + File.separator + entry.name

                    if (!entry.isDirectory) {
                        extractFile(input, filePath)
                    } else {
                        val dir = File(filePath)
                        dir.mkdir()
                    }

                }

            }
        }
    }

    private fun extractFile(inputStream: InputStream, destFilePath: String) {
        val bos = BufferedOutputStream(FileOutputStream(destFilePath))
        val bytesIn = ByteArray(BUFFER_SIZE)
        var read: Int
        while (inputStream.read(bytesIn).also { read = it } != -1) {
            bos.write(bytesIn, 0, read)
        }
        bos.close()
    }
}