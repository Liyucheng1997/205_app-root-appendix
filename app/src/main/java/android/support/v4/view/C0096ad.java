package android.support.v4.view;

import android.view.MotionEvent;

/* JADX INFO: renamed from: android.support.v4.view.ad */
/* JADX INFO: loaded from: classes.dex */
class C0096ad {
    /* JADX INFO: renamed from: a */
    public static int m353a(MotionEvent motionEvent) {
        return motionEvent.getPointerCount();
    }

    /* JADX INFO: renamed from: a */
    public static int m354a(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    /* JADX INFO: renamed from: b */
    public static int m355b(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    /* JADX INFO: renamed from: c */
    public static float m356c(MotionEvent motionEvent, int i) {
        return motionEvent.getX(i);
    }

    /* JADX INFO: renamed from: d */
    public static float m357d(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }
}
