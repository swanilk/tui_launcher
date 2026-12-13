package com.android.terminal.launcher;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(AppLauncherPlugin.class);
        super.onCreate(savedInstanceState);
        setupImmersiveGestureMode();
        configureWebViewRendererPriority();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            applyImmersiveNavigationBar();
        }
    }

    private void configureWebViewRendererPriority() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && getBridge() != null) {
                WebView webView = getBridge().getWebView();
                if (webView != null) {
                    webView.setRendererPriorityPolicy(WebView.RENDERER_PRIORITY_BOUND, false);
                }
            }
        } catch (Exception ignored) {}
    }

    private void setupImmersiveGestureMode() {
        try {
            final Window window = getWindow();
            if (window == null) return;
            WindowCompat.setDecorFitsSystemWindows(window, false);
            window.setNavigationBarColor(Color.TRANSPARENT);
            applyImmersiveNavigationBar();
        } catch (Exception ignored) {}
    }

    private void applyImmersiveNavigationBar() {
        try {
            final Window window = getWindow();
            if (window == null) return;
            View decorView = window.getDecorView();
            if (decorView == null) return;

            WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, decorView);
            if (controller != null) {
                controller.hide(WindowInsetsCompat.Type.navigationBars());
                controller.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } catch (Exception ignored) {}
    }
}
