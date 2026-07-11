package android.support.v4.view;

import android.database.DataSetObserver;

/* JADX INFO: renamed from: android.support.v4.view.af */
/* JADX INFO: loaded from: classes.dex */
class C0098af extends DataSetObserver implements InterfaceC0135bp, InterfaceC0136bq {

    /* JADX INFO: renamed from: a */
     /* synthetic */ PagerTitleStrip f384a;

    /* JADX INFO: renamed from: b */
    private int f385b;

    @Override // android.support.v4.view.InterfaceC0136bq
    /* JADX INFO: renamed from: a */
    public void mo316a(int i) {
        if (this.f385b == 0) {
            this.f384a.m275a(this.f384a.f301a.getCurrentItem(), this.f384a.f301a.getAdapter());
            this.f384a.mo273a(this.f384a.f301a.getCurrentItem(), this.f384a.f307g >= 0.0f ? this.f384a.f307g : 0.0f, true);
        }
    }

    @Override // android.support.v4.view.InterfaceC0136bq
    /* JADX INFO: renamed from: a */
    public void mo317a(int i, float f, int i2) {
        if (f > 0.5f) {
            i++;
        }
        this.f384a.mo273a(i, f, false);
    }

    @Override // android.support.v4.view.InterfaceC0135bp
    /* JADX INFO: renamed from: a */
    public void mo378a(AbstractC0097ae abstractC0097ae, AbstractC0097ae abstractC0097ae2) {
        this.f384a.m276a(abstractC0097ae, abstractC0097ae2);
    }

    @Override // android.support.v4.view.InterfaceC0136bq
    /* JADX INFO: renamed from: b */
    public void mo318b(int i) {
        this.f385b = i;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        this.f384a.m275a(this.f384a.f301a.getCurrentItem(), this.f384a.f301a.getAdapter());
        this.f384a.mo273a(this.f384a.f301a.getCurrentItem(), this.f384a.f307g >= 0.0f ? this.f384a.f307g : 0.0f, true);
    }
}
