package com.ghosun.dict.activity;

import android.widget.AbsListView;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gj */
/* JADX INFO: loaded from: classes.dex */
class C0415gj implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordNoteActivity f1832a;

    C0415gj(WordNoteActivity wordNoteActivity) {
        this.f1832a = wordNoteActivity;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f1832a.f1503l && this.f1832a.f1502k >= 0 && MyApplication.f617n.gu_id > 0) {
            this.f1832a.f1503l = false;
            this.f1832a.m1222b();
        }
    }
}
