package android.support.v4.view;

import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.bb */
/* JADX INFO: loaded from: classes.dex */
public class C0121bb {
    /* JADX INFO: renamed from: a */
    public static void m427a(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: a */
    public static void m428a(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    /* JADX INFO: renamed from: a */
    public static void m429a(View view, int i, int i2, int i3, int i4) {
        view.postInvalidate(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public static void m430a(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: renamed from: b */
    public static int m431b(View view) {
        return view.getImportantForAccessibility();
    }
}
