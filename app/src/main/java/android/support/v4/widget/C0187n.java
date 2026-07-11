package android.support.v4.widget;

import android.os.Build;

/* JADX INFO: renamed from: android.support.v4.widget.n */
/* JADX INFO: loaded from: classes.dex */
public class C0187n {

    /* JADX INFO: renamed from: b */
    static final InterfaceC0188o f515b;

    /* JADX INFO: renamed from: a */
    Object f516a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 14) {
            f515b = new C0191r();
        } else if (i >= 9) {
            f515b = new C0190q();
        } else {
            f515b = new C0189p();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m627a(int i, int i2, int i3, int i4, int i5) {
        f515b.mo635a(this.f516a, i, i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: a */
    public boolean m628a() {
        return f515b.mo636a(this.f516a);
    }

    /* JADX INFO: renamed from: b */
    public int m629b() {
        return f515b.mo637b(this.f516a);
    }

    /* JADX INFO: renamed from: c */
    public int m630c() {
        return f515b.mo638c(this.f516a);
    }

    /* JADX INFO: renamed from: d */
    public int m631d() {
        return f515b.mo641f(this.f516a);
    }

    /* JADX INFO: renamed from: e */
    public int m632e() {
        return f515b.mo642g(this.f516a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m633f() {
        return f515b.mo639d(this.f516a);
    }

    /* JADX INFO: renamed from: g */
    public void m634g() {
        f515b.mo640e(this.f516a);
    }
}
