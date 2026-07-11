package android.support.v4.view;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.az */
/* JADX INFO: loaded from: classes.dex */
class C0118az {
    /* JADX INFO: renamed from: a */
    public static int m413a(View view) {
        return view.getLayerType();
    }

    /* JADX INFO: renamed from: a */
    static long m414a() {
        return ValueAnimator.getFrameDelay();
    }

    /* JADX INFO: renamed from: a */
    public static void m415a(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }
}
