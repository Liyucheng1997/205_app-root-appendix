package android.support.v4.view;

import android.graphics.Paint;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.at */
/* JADX INFO: loaded from: classes.dex */
class C0112at extends C0111as {
    C0112at() {
    }

    @Override // android.support.v4.view.C0110ar
    /* JADX INFO: renamed from: a */
    long mo400a() {
        return C0118az.m414a();
    }

    @Override // android.support.v4.view.C0110ar, android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public void mo402a(View view, int i, Paint paint) {
        C0118az.m415a(view, i, paint);
    }

    @Override // android.support.v4.view.C0110ar, android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public void mo403a(View view, Paint paint) {
        mo402a(view, mo410d(view), paint);
        view.invalidate();
    }

    @Override // android.support.v4.view.C0110ar, android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: d */
    public int mo410d(View view) {
        return C0118az.m413a(view);
    }
}
