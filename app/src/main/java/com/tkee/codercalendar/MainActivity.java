package com.tkee.codercalendar;

import android.os.Bundle;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class MainActivity extends AppCompatActivity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        webView.setWebViewClient(new WebViewClient());
        
        // 启用JavaScript
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        
        try {
            // 直接从Assets目录加载文件
            Log.d("CoderCalendar", "尝试从Assets加载index.html");
            webView.loadUrl("file:///android_asset/www/index.html");
        } catch (Exception e) {
            Log.e("CoderCalendar", "加载HTML时出错", e);
            Toast.makeText(this, "加载出错: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    
    private void copyAsset(String assetName, File destFile) throws IOException {
        InputStream in = null;
        OutputStream out = null;
        try {
            in = getAssets().open(assetName);
            out = new FileOutputStream(destFile);
            
            byte[] buffer = new byte[1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    // 忽略
                }
            }
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    // 忽略
                }
            }
        }
    }
}
