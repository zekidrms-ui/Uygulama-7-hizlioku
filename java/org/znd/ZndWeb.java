package org.znd;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.*;
import android.widget.FrameLayout;

public class ZndWeb {
    private static final int PICK = 4101;
    private static ValueCallback<Uri[]> callback;

    public static void open(final Activity act, String url) {
        final WebView web = new WebView(act);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        s.setAllowFileAccessFromFileURLs(true);

        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, String u) {
                if (u.startsWith("file:")) return false;
                try {
                    act.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u)));
                } catch (Exception e) { }
                return true;
            }
        });

        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
                if (callback != null) callback.onReceiveValue(null);
                callback = cb;
                Intent i = new Intent(Intent.ACTION_GET_CONTENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("*/*");
                i.putExtra(Intent.EXTRA_MIME_TYPES, new String[] {
                    "application/pdf", "text/plain",
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"});
                try {
                    act.startActivityForResult(i, PICK);
                } catch (Exception e) {
                    callback = null;
                    return false;
                }
                return true;
            }
        });

        web.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int code, KeyEvent e) {
                if (code != KeyEvent.KEYCODE_BACK) return false;
                if (e.getAction() == KeyEvent.ACTION_UP) {
                    web.evaluateJavascript(
                        "(function(){var g=document.getElementById('geri');"
                        + "if(g&&!g.hidden){g.click();return true}return false})()",
                        new ValueCallback<String>() {
                            @Override
                            public void onReceiveValue(String r) {
                                if (!"true".equals(r)) act.moveTaskToBack(true);
                            }
                        });
                }
                return true;
            }
        });

        FrameLayout box = new FrameLayout(act);
        box.setBackgroundColor(Color.BLACK);
        box.setFitsSystemWindows(true);
        box.addView(web, new FrameLayout.LayoutParams(-1, -1));
        act.addContentView(box, new ViewGroup.LayoutParams(-1, -1));
        box.requestApplyInsets();
        web.requestFocus();
        web.loadUrl(url);
    }

    public static void onResult(int request, int result, Intent data) {
        if (request != PICK || callback == null) return;
        final ValueCallback<Uri[]> cb = callback;
        callback = null;
        final Uri[] files = WebChromeClient.FileChooserParams.parseResult(result, data);
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() { cb.onReceiveValue(files); }
        });
    }
}
