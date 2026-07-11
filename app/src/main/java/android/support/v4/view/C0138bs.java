package android.support.v4.view;

import android.database.DataSetObserver;

/* JADX INFO: renamed from: android.support.v4.view.bs */
/* JADX INFO: loaded from: classes.dex */
class C0138bs extends DataSetObserver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ViewPager f403a;

    private C0138bs(ViewPager viewPager) {
        this.f403a = viewPager;
    }

    /* synthetic */ C0138bs(ViewPager viewPager, C0128bi c0128bi) {
        this(viewPager);
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        this.f403a.m311b();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f403a.m311b();
    }
}
