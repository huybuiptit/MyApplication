package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import org.opencv.android.OpenCVLoader;
import org.opencv.core.CvType;
import org.opencv.core.Mat;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "OpenCV_Test";

    static {
        if (OpenCVLoader.initDebug()) {
            Log.d(TAG, "✅ OpenCV đã load thành công!");
        } else {
            Log.d(TAG, "❌ Không thể load OpenCV!");
        }
        System.loadLibrary("opencv_java4");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Test tạo ma trận 3x3 đơn vị
        Mat mat = Mat.eye(3, 3, CvType.CV_8UC1);
        Log.d(TAG, "Ma trận test:\n" + mat.dump());
    }
}
