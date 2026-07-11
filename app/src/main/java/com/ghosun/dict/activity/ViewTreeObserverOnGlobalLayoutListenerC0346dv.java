package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dv */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0346dv implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1744a;

    ViewTreeObserverOnGlobalLayoutListenerC0346dv(WordCardRememberActivity wordCardRememberActivity) {
        this.f1744a = wordCardRememberActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1744a.f1306s.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1744a.f1283Q = this.f1744a.f1306s.getHeight();
        this.f1744a.m1117a();
    }
}
