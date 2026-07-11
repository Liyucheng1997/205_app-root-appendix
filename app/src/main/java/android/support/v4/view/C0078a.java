package android.support.v4.view;

import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.p012a.C0079a;
import android.support.v4.view.p012a.C0085g;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: android.support.v4.view.a */
/* JADX INFO: loaded from: classes.dex */
public class C0078a {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC0143d f373b;

    /* JADX INFO: renamed from: c */
    private static final Object f374c;

    /* JADX INFO: renamed from: a */
    final Object f375a = f373b.mo417a(this);

    static {
        if (Build.VERSION.SDK_INT >= 16) {
            f373b = new C0144e();
        } else if (Build.VERSION.SDK_INT >= 14) {
            f373b = new C0119b();
        } else {
            f373b = new C0146g();
        }
        f374c = f373b.mo416a();
    }

    /* JADX INFO: renamed from: a */
    public C0085g m319a(View view) {
        return f373b.mo449a(f374c, view);
    }

    /* JADX INFO: renamed from: a */
    Object m320a() {
        return this.f375a;
    }

    /* JADX INFO: renamed from: a */
    public void m321a(View view, int i) {
        f373b.mo418a(f374c, view, i);
    }

    /* JADX INFO: renamed from: a */
    public void mo322a(View view, C0079a c0079a) {
        f373b.mo419a(f374c, view, c0079a);
    }

    /* JADX INFO: renamed from: a */
    public void m323a(View view, AccessibilityEvent accessibilityEvent) {
        f373b.mo424d(f374c, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo324a(View view, int i, Bundle bundle) {
        return f373b.mo450a(f374c, view, i, bundle);
    }

    /* JADX INFO: renamed from: a */
    public boolean m325a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return f373b.mo421a(f374c, viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public boolean m326b(View view, AccessibilityEvent accessibilityEvent) {
        return f373b.mo420a(f374c, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: c */
    public void m327c(View view, AccessibilityEvent accessibilityEvent) {
        f373b.mo423c(f374c, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: d */
    public void mo328d(View view, AccessibilityEvent accessibilityEvent) {
        f373b.mo422b(f374c, view, accessibilityEvent);
    }
}
