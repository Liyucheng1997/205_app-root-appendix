package android.support.v4.widget;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: android.support.v4.widget.ad */
/* JADX INFO: loaded from: classes.dex */
class C0170ad extends C0169ac {

    /* JADX INFO: renamed from: a */
    private Method f476a;

    /* JADX INFO: renamed from: b */
    private Field f477b;

    C0170ad() {
        try {
            this.f476a = View.class.getDeclaredMethod("getDisplayList", (Class[]) null);
        } catch (NoSuchMethodException e) {
            Log.e("SlidingPaneLayout", "Couldn't fetch getDisplayList method; dimming won't work right.", e);
        }
        try {
            this.f477b = View.class.getDeclaredField("mRecreateDisplayList");
            this.f477b.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            Log.e("SlidingPaneLayout", "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e2);
        }
    }

    @Override // android.support.v4.widget.C0169ac, android.support.v4.widget.InterfaceC0168ab
    /* JADX INFO: renamed from: a */
    public void mo549a(SlidingPaneLayout slidingPaneLayout, View view) {
        if (this.f476a == null || this.f477b == null) {
            view.invalidate();
            return;
        }
        try {
            this.f477b.setBoolean(view, true);
            this.f476a.invoke(view, (Object[]) null);
        } catch (Exception e) {
            Log.e("SlidingPaneLayout", "Error refreshing display list state", e);
        }
        super.mo549a(slidingPaneLayout, view);
    }
}
