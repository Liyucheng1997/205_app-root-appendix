package com.ghosun.dict.activity;

import android.view.ViewTreeObserver;
import android.widget.Button;

/* JADX INFO: renamed from: com.ghosun.dict.activity.eg */
/* JADX INFO: loaded from: classes.dex */
class ViewTreeObserverOnGlobalLayoutListenerC0358eg implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardSpellSentenceActivity f1760a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ Button f1761b;

    ViewTreeObserverOnGlobalLayoutListenerC0358eg(WordCardSpellSentenceActivity wordCardSpellSentenceActivity, Button button) {
        this.f1760a = wordCardSpellSentenceActivity;
        this.f1761b = button;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f1761b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        this.f1760a.m1140a(this.f1761b);
    }
}
