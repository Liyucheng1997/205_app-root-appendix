package android.support.v4.widget;

import android.widget.OverScroller;

/* JADX INFO: renamed from: android.support.v4.widget.s */
/* JADX INFO: loaded from: classes.dex */
class C0192s {
    /* JADX INFO: renamed from: a */
    public static void m643a(Object obj, int i, int i2, int i3, int i4, int i5) {
        ((OverScroller) obj).startScroll(i, i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m644a(Object obj) {
        return ((OverScroller) obj).isFinished();
    }

    /* JADX INFO: renamed from: b */
    public static int m645b(Object obj) {
        return ((OverScroller) obj).getCurrX();
    }

    /* JADX INFO: renamed from: c */
    public static int m646c(Object obj) {
        return ((OverScroller) obj).getCurrY();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m647d(Object obj) {
        return ((OverScroller) obj).computeScrollOffset();
    }

    /* JADX INFO: renamed from: e */
    public static void m648e(Object obj) {
        ((OverScroller) obj).abortAnimation();
    }

    /* JADX INFO: renamed from: f */
    public static int m649f(Object obj) {
        return ((OverScroller) obj).getFinalX();
    }

    /* JADX INFO: renamed from: g */
    public static int m650g(Object obj) {
        return ((OverScroller) obj).getFinalY();
    }
}
