package android.support.v4.view;

import android.graphics.Paint;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.ar */
/* JADX INFO: loaded from: classes.dex */
class C0110ar implements InterfaceC0116ax {
    C0110ar() {
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public int mo399a(View view) {
        return 2;
    }

    /* JADX INFO: renamed from: a */
    long mo400a() {
        return 10L;
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public void mo401a(View view, int i, int i2, int i3, int i4) {
        view.postInvalidateDelayed(mo400a(), i, i2, i3, i4);
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public void mo402a(View view, int i, Paint paint) {
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public void mo403a(View view, Paint paint) {
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public void mo404a(View view, C0078a c0078a) {
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public void mo405a(View view, Runnable runnable) {
        view.postDelayed(runnable, mo400a());
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: a */
    public boolean mo406a(View view, int i) {
        return false;
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: b */
    public void mo407b(View view) {
        view.postInvalidateDelayed(mo400a());
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: b */
    public void mo408b(View view, int i) {
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: c */
    public int mo409c(View view) {
        return 0;
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: d */
    public int mo410d(View view) {
        return 0;
    }

    @Override // android.support.v4.view.InterfaceC0116ax
    /* JADX INFO: renamed from: e */
    public int mo411e(View view) {
        return 0;
    }
}
