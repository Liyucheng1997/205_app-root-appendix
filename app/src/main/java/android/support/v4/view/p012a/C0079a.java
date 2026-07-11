package android.support.v4.view.p012a;

import android.os.Build;

/* JADX INFO: renamed from: android.support.v4.view.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0079a {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC0081c f376a;

    /* JADX INFO: renamed from: b */
    private final Object f377b;

    static {
        if (Build.VERSION.SDK_INT >= 16) {
            f376a = new C0082d();
        } else if (Build.VERSION.SDK_INT >= 14) {
            f376a = new C0080b();
        } else {
            f376a = new C0083e();
        }
    }

    public C0079a(Object obj) {
        this.f377b = obj;
    }

    /* JADX INFO: renamed from: a */
    public Object m329a() {
        return this.f377b;
    }

    /* JADX INFO: renamed from: a */
    public void m330a(int i) {
        f376a.mo333a(this.f377b, i);
    }

    /* JADX INFO: renamed from: a */
    public void m331a(CharSequence charSequence) {
        f376a.mo334a(this.f377b, charSequence);
    }

    /* JADX INFO: renamed from: a */
    public void m332a(boolean z) {
        f376a.mo335a(this.f377b, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C0079a c0079a = (C0079a) obj;
            if (this.f377b == null) {
                return c0079a.f377b == null;
            }
            return this.f377b.equals(c0079a.f377b);
        }
        return false;
    }

    public int hashCode() {
        if (this.f377b == null) {
            return 0;
        }
        return this.f377b.hashCode();
    }
}
