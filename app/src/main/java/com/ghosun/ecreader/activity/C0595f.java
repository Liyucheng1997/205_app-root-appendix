package com.ghosun.ecreader.activity;

import android.widget.AbsListView;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.f */
/* JADX INFO: loaded from: classes.dex */
class C0595f implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialWordListActivity f2390a;

    C0595f(SpecialWordListActivity specialWordListActivity) {
        this.f2390a = specialWordListActivity;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1 && this.f2390a.f2364b && this.f2390a.f2363a >= 0) {
            this.f2390a.f2364b = false;
            new AsyncTaskC0597h(this.f2390a).execute(1);
        }
    }
}
