package android.support.v4.view;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: android.support.v4.view.bd */
/* JADX INFO: loaded from: classes.dex */
public class C0123bd {

    /* JADX INFO: renamed from: a */
    static final InterfaceC0126bg f389a;

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f389a = new C0125bf();
        } else {
            f389a = new C0124be();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m434a(ViewConfiguration viewConfiguration) {
        return f389a.mo435a(viewConfiguration);
    }
}
