package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dx */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0348dx implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1746a;

    ViewTreeObserverOnGlobalLayoutListenerC0348dx(WordCardRememberActivity wordCardRememberActivity) {
        this.f1746a = wordCardRememberActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1746a.f1312y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1746a.f1284R = this.f1746a.f1312y.getHeight();
        this.f1746a.m1117a();
    }
}
