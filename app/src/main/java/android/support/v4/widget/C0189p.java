package android.support.v4.widget;

import android.widget.Scroller;

/* JADX INFO: renamed from: android.support.v4.widget.p */
/* JADX INFO: loaded from: classes.dex */
class C0189p implements InterfaceC0188o {
    C0189p() {
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj, int i, int i2, int i3, int i4, int i5) {
        ((Scroller) obj).startScroll(i, i2, i3, i4, i5);
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: a */
    public boolean mo636a(Object obj) {
        return ((Scroller) obj).isFinished();
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: b */
    public int mo637b(Object obj) {
        return ((Scroller) obj).getCurrX();
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: c */
    public int mo638c(Object obj) {
        return ((Scroller) obj).getCurrY();
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: d */
    public boolean mo639d(Object obj) {
        return ((Scroller) obj).computeScrollOffset();
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: e */
    public void mo640e(Object obj) {
        ((Scroller) obj).abortAnimation();
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: f */
    public int mo641f(Object obj) {
        return ((Scroller) obj).getFinalX();
    }

    @Override // android.support.v4.widget.InterfaceC0188o
    /* JADX INFO: renamed from: g */
    public int mo642g(Object obj) {
        return ((Scroller) obj).getFinalY();
    }
}
