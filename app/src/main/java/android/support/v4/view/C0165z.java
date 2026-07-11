package android.support.v4.view;

import android.os.Build;
import android.view.MotionEvent;
import com.tencent.p037mm.sdk.platformtools.Util;

/* JADX INFO: renamed from: android.support.v4.view.z */
/* JADX INFO: loaded from: classes.dex */
public class C0165z {

    /* JADX INFO: renamed from: a */
    static final InterfaceC0095ac f415a;

    static {
        if (Build.VERSION.SDK_INT >= 5) {
            f415a = new C0094ab();
        } else {
            f415a = new C0093aa();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m487a(MotionEvent motionEvent) {
        return motionEvent.getAction() & Util.MASK_8BIT;
    }

    /* JADX INFO: renamed from: a */
    public static int m488a(MotionEvent motionEvent, int i) {
        return f415a.mo349a(motionEvent, i);
    }

    /* JADX INFO: renamed from: b */
    public static int m489b(MotionEvent motionEvent) {
        return (motionEvent.getAction() & 65280) >> 8;
    }

    /* JADX INFO: renamed from: b */
    public static int m490b(MotionEvent motionEvent, int i) {
        return f415a.mo350b(motionEvent, i);
    }

    /* JADX INFO: renamed from: c */
    public static float m491c(MotionEvent motionEvent, int i) {
        return f415a.mo351c(motionEvent, i);
    }

    /* JADX INFO: renamed from: c */
    public static int m492c(MotionEvent motionEvent) {
        return f415a.mo348a(motionEvent);
    }

    /* JADX INFO: renamed from: d */
    public static float m493d(MotionEvent motionEvent, int i) {
        return f415a.mo352d(motionEvent, i);
    }
}
