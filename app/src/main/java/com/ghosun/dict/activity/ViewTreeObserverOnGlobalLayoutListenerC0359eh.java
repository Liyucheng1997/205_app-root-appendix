package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.eh */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0359eh implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardSpellSentenceActivity f1762a;

    ViewTreeObserverOnGlobalLayoutListenerC0359eh(WordCardSpellSentenceActivity wordCardSpellSentenceActivity) {
        this.f1762a = wordCardSpellSentenceActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1762a.f1368r.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1762a.m1140a(this.f1762a.f1368r);
    }
}
