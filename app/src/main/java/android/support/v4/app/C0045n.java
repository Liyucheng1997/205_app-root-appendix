package android.support.v4.app;

import android.view.View;

/* JADX INFO: renamed from: android.support.v4.app.n */
/* JADX INFO: loaded from: classes.dex */
class C0045n implements InterfaceC0051t {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ComponentCallbacksC0044m f179a;

    C0045n(ComponentCallbacksC0044m componentCallbacksC0044m) {
        this.f179a = componentCallbacksC0044m;
    }

    @Override // android.support.v4.app.InterfaceC0051t
    /* JADX INFO: renamed from: a */
    public View mo134a(int i) {
        if (this.f179a.f155R == null) {
            throw new IllegalStateException("Fragment does not have a view");
        }
        return this.f179a.f155R.findViewById(i);
    }
}
