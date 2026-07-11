package com.ghosun.dict.activity;

import android.widget.AbsListView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gr */
/* JADX INFO: loaded from: classes.dex */
class C0423gr implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordNotePersonActivity f1842a;

    C0423gr(WordNotePersonActivity wordNotePersonActivity) {
        this.f1842a = wordNotePersonActivity;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f1842a.f1541i && this.f1842a.f1540h >= 0) {
            this.f1842a.f1541i = false;
            this.f1842a.m1240a();
        }
    }
}
