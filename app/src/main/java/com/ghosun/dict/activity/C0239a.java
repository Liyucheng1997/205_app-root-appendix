package com.ghosun.dict.activity;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.a */
/* JADX INFO: loaded from: classes.dex */
class C0239a extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Browser f1566a;

    C0239a(Browser browser) {
        this.f1566a = browser;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        if (i >= 80) {
            this.f1566a.f665k.setVisibility(8);
        }
    }
}
