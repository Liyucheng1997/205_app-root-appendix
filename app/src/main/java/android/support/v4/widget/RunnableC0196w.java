package android.support.v4.widget;

import android.support.v4.view.C0109aq;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.widget.w */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0196w implements Runnable {

    /* JADX INFO: renamed from: a */
    final View f517a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ SlidingPaneLayout f518b;

    RunnableC0196w(SlidingPaneLayout slidingPaneLayout, View view) {
        this.f518b = slidingPaneLayout;
        this.f517a = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f517a.getParent() == this.f518b) {
            C0109aq.m389a(this.f517a, 0, null);
            this.f518b.m538d(this.f517a);
        }
        this.f518b.f474t.remove(this);
    }
}
