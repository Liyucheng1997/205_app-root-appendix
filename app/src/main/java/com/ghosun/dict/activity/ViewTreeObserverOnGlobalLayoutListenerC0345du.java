package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.du */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0345du implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1743a;

    ViewTreeObserverOnGlobalLayoutListenerC0345du(WordCardRememberActivity wordCardRememberActivity) {
        this.f1743a = wordCardRememberActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1743a.f1307t.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1743a.f1282P = this.f1743a.f1307t.getHeight();
        this.f1743a.m1117a();
    }
}
