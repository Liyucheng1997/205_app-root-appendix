package android.support.v4.view;

import android.os.Bundle;
import android.support.v4.view.p012a.C0079a;
import android.support.v4.view.p012a.C0085g;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: android.support.v4.view.f */
/* JADX INFO: loaded from: classes.dex */
class C0145f implements InterfaceC0152m {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0078a f409a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C0144e f410b;

    C0145f(C0144e c0144e, C0078a c0078a) {
        this.f410b = c0144e;
        this.f409a = c0078a;
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: a */
    public Object mo451a(View view) {
        C0085g c0085gM319a = this.f409a.m319a(view);
        if (c0085gM319a != null) {
            return c0085gM319a.m340a();
        }
        return null;
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: a */
    public void mo452a(View view, int i) {
        this.f409a.m321a(view, i);
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: a */
    public void mo453a(View view, Object obj) {
        this.f409a.mo322a(view, new C0079a(obj));
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: a */
    public boolean mo454a(View view, int i, Bundle bundle) {
        return this.f409a.mo324a(view, i, bundle);
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: a */
    public boolean mo455a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f409a.m326b(view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: a */
    public boolean mo456a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f409a.m325a(viewGroup, view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: b */
    public void mo457b(View view, AccessibilityEvent accessibilityEvent) {
        this.f409a.mo328d(view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: c */
    public void mo458c(View view, AccessibilityEvent accessibilityEvent) {
        this.f409a.m327c(view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0152m
    /* JADX INFO: renamed from: d */
    public void mo459d(View view, AccessibilityEvent accessibilityEvent) {
        this.f409a.m323a(view, accessibilityEvent);
    }
}
