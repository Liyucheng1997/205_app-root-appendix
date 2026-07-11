package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dt */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0344dt implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1742a;

    ViewTreeObserverOnGlobalLayoutListenerC0344dt(WordCardRememberActivity wordCardRememberActivity) {
        this.f1742a = wordCardRememberActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1742a.f1305r.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1742a.f1281O = this.f1742a.f1305r.getHeight();
        this.f1742a.m1117a();
    }
}
