package com.ghosun.dict.activity;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fg */
/* JADX INFO: loaded from: classes.dex */
class C0385fg extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1799a;

    C0385fg(WordMeaning wordMeaning) {
        this.f1799a = wordMeaning;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
    }
}
