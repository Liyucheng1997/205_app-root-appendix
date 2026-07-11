package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dw */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0347dw implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1745a;

    ViewTreeObserverOnGlobalLayoutListenerC0347dw(WordCardRememberActivity wordCardRememberActivity) {
        this.f1745a = wordCardRememberActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1745a.f1308u.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1745a.f1285S = this.f1745a.f1308u.getHeight();
        this.f1745a.m1117a();
    }
}
