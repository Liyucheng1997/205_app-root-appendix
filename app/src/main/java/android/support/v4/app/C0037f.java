package android.support.v4.app;

import android.R;
import android.app.Activity;
import android.util.Log;

/* JADX INFO: renamed from: android.support.v4.app.f */
/* JADX INFO: loaded from: classes.dex */
class C0037f {

    /* JADX INFO: renamed from: a */
    private static final int[] f96a = {R.attr.homeAsUpIndicator};

    /* JADX INFO: renamed from: a */
    public static Object m78a(Object obj, Activity activity, int i) {
        Object c0038g = obj == null ? new C0038g(activity) : obj;
        C0038g c0038g2 = (C0038g) c0038g;
        if (c0038g2.f97a != null) {
            try {
                c0038g2.f98b.invoke(activity.getActionBar(), Integer.valueOf(i));
            } catch (Exception e) {
                Log.w("ActionBarDrawerToggleHoneycomb", "Couldn't set content description via JB-MR2 API", e);
            }
        }
        return c0038g;
    }
}
