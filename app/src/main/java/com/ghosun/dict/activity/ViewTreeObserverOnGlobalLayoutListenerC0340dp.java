package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dp */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0340dp implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardLineActivity f1737a;

    ViewTreeObserverOnGlobalLayoutListenerC0340dp(WordCardLineActivity wordCardLineActivity) {
        this.f1737a = wordCardLineActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1737a.f1237l.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1737a.f1251z = this.f1737a.f1237l.getHeight();
        this.f1737a.m1101a();
    }
}
