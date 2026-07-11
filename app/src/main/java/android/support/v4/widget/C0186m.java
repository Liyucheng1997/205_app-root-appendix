package android.support.v4.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: android.support.v4.widget.m */
/* JADX INFO: loaded from: classes.dex */
class C0186m {
    /* JADX INFO: renamed from: a */
    public static Object m620a(Context context) {
        return new EdgeEffect(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m621a(Object obj, int i, int i2) {
        ((EdgeEffect) obj).setSize(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m622a(Object obj) {
        return ((EdgeEffect) obj).isFinished();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m623a(Object obj, float f) {
        ((EdgeEffect) obj).onPull(f);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m624a(Object obj, Canvas canvas) {
        return ((EdgeEffect) obj).draw(canvas);
    }

    /* JADX INFO: renamed from: b */
    public static void m625b(Object obj) {
        ((EdgeEffect) obj).finish();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m626c(Object obj) {
        EdgeEffect edgeEffect = (EdgeEffect) obj;
        edgeEffect.onRelease();
        return edgeEffect.isFinished();
    }
}
