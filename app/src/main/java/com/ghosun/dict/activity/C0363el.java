package com.ghosun.dict.activity;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.el */
/* JADX INFO: loaded from: classes.dex */
class C0363el extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardWebActivity f1768a;

    C0363el(WordCardWebActivity wordCardWebActivity) {
        this.f1768a = wordCardWebActivity;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        if (i >= 80) {
            this.f1768a.f1423o.setVisibility(8);
        }
    }
}
