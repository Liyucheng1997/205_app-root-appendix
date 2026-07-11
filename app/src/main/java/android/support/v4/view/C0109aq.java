package android.support.v4.view;

import android.graphics.Paint;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.aq */
/* JADX INFO: loaded from: classes.dex */
public class C0109aq {

    /* JADX INFO: renamed from: a */
    static  InterfaceC0116ax f388a;

    static { _staticInit0(); }
    private static void _staticInit0() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            f388a = new C0115aw();
            return;
        }
        if (i >= 16) {
            f388a = new C0114av();
            return;
        }
        if (i >= 14) {
            f388a = new C0113au();
            return;
        }
        if (i >= 11) {
            f388a = new C0112at();
        } else if (i >= 9) {
            f388a = new C0111as();
        } else {
            f388a = new C0110ar();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m387a(View view) {
        return f388a.mo399a(view);
    }

    /* JADX INFO: renamed from: a */
    public static void m388a(View view, int i, int i2, int i3, int i4) {
        f388a.mo401a(view, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public static void m389a(View view, int i, Paint paint) {
        f388a.mo402a(view, i, paint);
    }

    /* JADX INFO: renamed from: a */
    public static void m390a(View view, Paint paint) {
        f388a.mo403a(view, paint);
    }

    /* JADX INFO: renamed from: a */
    public static void m391a(View view, C0078a c0078a) {
        f388a.mo404a(view, c0078a);
    }

    /* JADX INFO: renamed from: a */
    public static void m392a(View view, Runnable runnable) {
        f388a.mo405a(view, runnable);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m393a(View view, int i) {
        return f388a.mo406a(view, i);
    }

    /* JADX INFO: renamed from: b */
    public static void m394b(View view) {
        f388a.mo407b(view);
    }

    /* JADX INFO: renamed from: b */
    public static void m395b(View view, int i) {
        f388a.mo408b(view, i);
    }

    /* JADX INFO: renamed from: c */
    public static int m396c(View view) {
        return f388a.mo409c(view);
    }

    /* JADX INFO: renamed from: d */
    public static int m397d(View view) {
        return f388a.mo410d(view);
    }

    /* JADX INFO: renamed from: e */
    public static int m398e(View view) {
        return f388a.mo411e(view);
    }
}
