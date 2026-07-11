package android.support.v4.view;

import android.os.Build;

/* JADX INFO: renamed from: android.support.v4.view.n */
/* JADX INFO: loaded from: classes.dex */
public class C0153n {

    /* JADX INFO: renamed from: a */
    static final InterfaceC0154o f413a;

    static {
        if (Build.VERSION.SDK_INT >= 17) {
            f413a = new C0156q();
        } else {
            f413a = new C0155p();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m472a(int i, int i2) {
        return f413a.mo473a(i, i2);
    }
}
