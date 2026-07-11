package android.support.v4.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;

/* JADX INFO: renamed from: android.support.v4.widget.i */
/* JADX INFO: loaded from: classes.dex */
public class C0182i {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC0185l f513b;

    /* JADX INFO: renamed from: a */
    private Object f514a;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f513b = new C0184k();
        } else {
            f513b = new C0183j();
        }
    }

    public C0182i(Context context) {
        this.f514a = f513b.mo613a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m607a(int i, int i2) {
        f513b.mo614a(this.f514a, i, i2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m608a() {
        return f513b.mo615a(this.f514a);
    }

    /* JADX INFO: renamed from: a */
    public boolean m609a(float f) {
        return f513b.mo616a(this.f514a, f);
    }

    /* JADX INFO: renamed from: a */
    public boolean m610a(Canvas canvas) {
        return f513b.mo617a(this.f514a, canvas);
    }

    /* JADX INFO: renamed from: b */
    public void m611b() {
        f513b.mo618b(this.f514a);
    }

    /* JADX INFO: renamed from: c */
    public boolean m612c() {
        return f513b.mo619c(this.f514a);
    }
}
