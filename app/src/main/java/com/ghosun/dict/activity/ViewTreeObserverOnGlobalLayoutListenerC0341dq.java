package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dq */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0341dq implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardLineActivity f1738a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ TextView f1739b;

    ViewTreeObserverOnGlobalLayoutListenerC0341dq(WordCardLineActivity wordCardLineActivity, TextView textView) {
        this.f1738a = wordCardLineActivity;
        this.f1739b = textView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1739b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1738a.f1223A = this.f1739b.getHeight();
        this.f1738a.m1101a();
    }
}
