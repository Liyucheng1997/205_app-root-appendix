package com.ghosun.dict.activity;

import android.widget.AbsListView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gh */
/* JADX INFO: loaded from: classes.dex */
class C0413gh implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordNoteActivity f1830a;

    C0413gh(WordNoteActivity wordNoteActivity) {
        this.f1830a = wordNoteActivity;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f1830a.f1499h && this.f1830a.f1498g >= 0) {
            this.f1830a.f1499h = false;
            this.f1830a.m1220a();
        }
    }
}
