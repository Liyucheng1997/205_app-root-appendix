package android.support.v4.view;

import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.ba */
/* JADX INFO: loaded from: classes.dex */
class C0120ba {
    /* JADX INFO: renamed from: a */
    public static void m425a(View view, Object obj) {
        view.setAccessibilityDelegate((View.AccessibilityDelegate) obj);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m426a(View view, int i) {
        return view.canScrollHorizontally(i);
    }
}
