package com.ghosun.dict.activity;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gb */
/* JADX INFO: loaded from: classes.dex */
class C0407gb extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1824a;

    C0407gb(WordMeaning wordMeaning) {
        this.f1824a = wordMeaning;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i){
        super.onProgressChanged(webView, i);
        if (i >= 100) {
            try {
                if (MyApplication.f546b.getInt("AUTO_LOAD_PICTURE", 1) == 1) {
                    this.f1824a.m1194d(this.f1824a.f1458B);
                }
                this.f1824a.m1190c(this.f1824a.f1458B);
            } catch (Throwable t) {
                t.printStackTrace();
            }
        }
    }
}
