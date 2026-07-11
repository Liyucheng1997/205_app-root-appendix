package android.support.v4.app;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class NotificationCompat {

    /* JADX INFO: renamed from: a */
    private static  InterfaceC0026am f51a;

    public class BigPictureStyle extends AbstractC0031ar {
    }

    public class BigTextStyle extends AbstractC0031ar {
    }

    public class InboxStyle extends AbstractC0031ar {

        /* JADX INFO: renamed from: a */
        ArrayList f52a = new ArrayList();
    }

    static { _staticInit0(); }
    private static void _staticInit0() {
        if (Build.VERSION.SDK_INT >= 16) {
            f51a = new C0030aq();
            return;
        }
        if (Build.VERSION.SDK_INT >= 14) {
            f51a = new C0029ap();
        } else if (Build.VERSION.SDK_INT >= 11) {
            f51a = new C0028ao();
        } else {
            f51a = new C0027an();
        }
    }
}
