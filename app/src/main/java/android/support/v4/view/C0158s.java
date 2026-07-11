package android.support.v4.view;

import android.os.Build;
import android.view.KeyEvent;

/* JADX INFO: renamed from: android.support.v4.view.s */
/* JADX INFO: loaded from: classes.dex */
public class C0158s {

    /* JADX INFO: renamed from: a */
    static final InterfaceC0162w f414a;

    static {
        if (Build.VERSION.SDK_INT >= 11) {
            f414a = new C0161v();
        } else {
            f414a = new C0159t();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m475a(KeyEvent keyEvent) {
        return f414a.mo482b(keyEvent.getMetaState());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m476a(KeyEvent keyEvent, int i) {
        return f414a.mo481a(keyEvent.getMetaState(), i);
    }

    /* JADX INFO: renamed from: b */
    public static void m477b(KeyEvent keyEvent) {
        f414a.mo480a(keyEvent);
    }
}
