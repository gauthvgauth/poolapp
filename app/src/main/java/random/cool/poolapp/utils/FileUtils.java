package random.cool.poolapp.utils;

import android.content.Context;
import android.util.Log;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

import random.cool.poolapp.pool.PoolerData;

public class FileUtils {
    private static final String TAG = PoolerData.class.getName();

    public static String loadFromAssets(Context context, String fileName) {
        String contents;
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            contents = new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return contents;
    }

    public static void writeToInternalFile(Context context, String fileName, String contentToWrite) {
        String filePath = context.getFilesDir().getAbsolutePath() + "/" + fileName;
        write(context, filePath, contentToWrite);
    }

    public static void writeToExternalFile(Context context, String fileName, String contentToWrite) {
        String filePath = context.getExternalFilesDir(null).getAbsolutePath() + "/" + fileName;
        write(context, filePath, contentToWrite);
    }

    private static void write(Context context, String filePath, String contentToWrite) {
        try {
            Log.d(TAG, "Writing to: " + filePath);
            File file = new File(filePath);
            Writer writer = new BufferedWriter(new FileWriter(file));
            writer.write(contentToWrite.toString());
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
