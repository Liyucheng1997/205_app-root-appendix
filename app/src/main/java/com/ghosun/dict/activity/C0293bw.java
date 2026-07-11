package com.ghosun.dict.activity;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bw */
/* JADX INFO: loaded from: classes.dex */
class C0293bw extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WebReader f1658a;

    C0293bw(WebReader webReader) {
        this.f1658a = webReader;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
    }
}
