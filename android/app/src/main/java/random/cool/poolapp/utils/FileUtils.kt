package random.cool.poolapp.utils

import android.content.Context
import android.util.Log
import random.cool.poolapp.pool.PoolerData
import java.io.*
import java.nio.charset.StandardCharsets

object FileUtils {
    private val TAG = PoolerData::class.java.name
    fun loadFromAssets(context: Context, fileName: String?): String? {
        val contents: String
        contents = try {
            val `is` = context.assets.open(fileName!!)
            val size = `is`.available()
            val buffer = ByteArray(size)
            `is`.read(buffer)
            `is`.close()
            String(buffer, StandardCharsets.UTF_8)
        } catch (ex: IOException) {
            ex.printStackTrace()
            return null
        }
        return contents
    }

    fun writeToInternalFile(context: Context, fileName: String, contentToWrite: String) {
        val filePath = context.filesDir.absolutePath + "/" + fileName
        write(context, filePath, contentToWrite)
    }

    fun writeToExternalFile(context: Context, fileName: String, contentToWrite: String) {
        val filePath = context.getExternalFilesDir(null)!!.absolutePath + "/" + fileName
        write(context, filePath, contentToWrite)
    }

    private fun write(context: Context, filePath: String, contentToWrite: String) {
        try {
            Log.d(TAG, "Writing to: $filePath")
            val file = File(filePath)
            val writer: Writer = BufferedWriter(FileWriter(file))
            writer.write(contentToWrite)
            writer.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
}