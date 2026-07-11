package android.support.v4.view;

import android.os.Build;
import android.view.VelocityTracker;

/* JADX INFO: renamed from: android.support.v4.view.al */
/* JADX INFO: loaded from: classes.dex */
public class C0104al {

    /* JADX INFO: renamed from: a */
    static final InterfaceC0107ao f387a;

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f387a = new C0106an();
        } else {
            f387a = new C0105am();
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m381a(VelocityTracker velocityTracker, int i) {
        return f387a.mo383a(velocityTracker, i);
    }

    /* JADX INFO: renamed from: b */
    public static float m382b(VelocityTracker velocityTracker, int i) {
        return f387a.mo384b(velocityTracker, i);
    }
}
