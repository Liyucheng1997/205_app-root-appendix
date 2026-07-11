package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ef */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0357ef implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardSpellSentenceActivity f1759a;

    ViewTreeObserverOnGlobalLayoutListenerC0357ef(WordCardSpellSentenceActivity wordCardSpellSentenceActivity) {
        this.f1759a = wordCardSpellSentenceActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1759a.f1366p.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1759a.f1346D = this.f1759a.f1366p.getWidth() - this.f1759a.f1347E;
        this.f1759a.m1139a(0);
    }
}
