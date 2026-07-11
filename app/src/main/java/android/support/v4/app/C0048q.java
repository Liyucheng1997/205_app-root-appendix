package android.support.v4.app;

import android.view.View;

/* JADX INFO: renamed from: android.support.v4.app.q */
/* JADX INFO: loaded from: classes.dex */
class C0048q implements InterfaceC0051t {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ FragmentActivity f181a;

    C0048q(FragmentActivity fragmentActivity) {
        this.f181a = fragmentActivity;
    }

    @Override // android.support.v4.app.InterfaceC0051t
    /* JADX INFO: renamed from: a */
    public View mo134a(int i) {
        return this.f181a.findViewById(i);
    }
}
