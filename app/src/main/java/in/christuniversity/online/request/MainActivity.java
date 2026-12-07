package in.christuniversity.online.request;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;

public class MainActivity extends Activity {

    // The live web app. Change this if the deployment link ever changes.
    private static final String APP_URL =
        "https://script.google.com/macros/s/AKfycby_-_AZ9mF4mafHY_vLyBZc_q4_7o2k4wyVl5_Bm-1RsHgNkm7Ahhq4QeayWxFwqNmd/exec";

    private WebView web;
    private ProgressBar progress;
    private View offline;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        web = findViewById(R.id.web);
        progress = findViewById(R.id.progress);
        offline = findViewById(R.id.offline);
        findViewById(R.id.retry).setOnClickListener(v -> {
            offline.setVisibility(View.GONE);
            web.setVisibility(View.VISIBLE);
            loadApp();
        });

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);

        // The form runs inside a Google-hosted frame, which needs cookies to work.
        CookieManager cm = CookieManager.getInstance();
        cm.setAcceptCookie(true);
        cm.setAcceptThirdPartyCookies(web, true);

        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int p) {
                progress.setProgress(p);
                progress.setVisibility(p < 100 ? View.VISIBLE : View.GONE);
            }
        });

        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req) {
                Uri u = req.getUrl();
                String host = u.getHost() == null ? "" : u.getHost();
                String scheme = u.getScheme() == null ? "" : u.getScheme();
                boolean google = host.endsWith("google.com") || host.endsWith("googleusercontent.com");
                if (scheme.startsWith("http") && google) return false; // stay in the app
                // Anything else (mailto:, tel:, other websites) opens outside the app
                try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception ignored) {}
                return true;
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                progress.setVisibility(View.VISIBLE);
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest req, WebResourceError error) {
                if (req.isForMainFrame() || req.getUrl().toString().startsWith(APP_URL)) {
                    web.setVisibility(View.GONE);
                    offline.setVisibility(View.VISIBLE);
                }
            }
        });

        if (savedInstanceState != null) web.restoreState(savedInstanceState);
        else loadApp();
    }

    // Shows the form inside a full-screen frame. When the Google page is embedded
    // like this, Google does not add its "created by a Google Apps Script user" bar.
    private void loadApp() {
        String html = "<!DOCTYPE html><html><head>"
            + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
            + "<style>html,body{margin:0;padding:0;height:100%;overflow:hidden;background:#F4F6FA}"
            + "iframe{position:fixed;inset:0;width:100%;height:100%;border:0}</style>"
            + "</head><body><iframe src='" + APP_URL + "' allow='clipboard-write'></iframe></body></html>";
        web.loadDataWithBaseURL("https://online.christuniversity.in/", html, "text/html", "utf-8", null);
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
