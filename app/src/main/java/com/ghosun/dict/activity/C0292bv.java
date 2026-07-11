package com.ghosun.dict.activity;

import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bv */
/* JADX INFO: loaded from: classes.dex */
class C0292bv extends WebViewClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WebReader f1657a;

    C0292bv(WebReader webReader) {
        this.f1657a = webReader;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return false;
    }
}
