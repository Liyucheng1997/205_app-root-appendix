package android.support.v4.view;

import android.support.v4.view.p012a.C0079a;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: android.support.v4.view.c */
/* JADX INFO: loaded from: classes.dex */
class C0142c implements InterfaceC0149j {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0078a f407a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C0119b f408b;

    C0142c(C0119b c0119b, C0078a c0078a) {
        this.f408b = c0119b;
        this.f407a = c0078a;
    }

    @Override // android.support.v4.view.InterfaceC0149j
    /* JADX INFO: renamed from: a */
    public void mo442a(View view, int i) {
        this.f407a.m321a(view, i);
    }

    @Override // android.support.v4.view.InterfaceC0149j
    /* JADX INFO: renamed from: a */
    public void mo443a(View view, Object obj) {
        this.f407a.mo322a(view, new C0079a(obj));
    }

    @Override // android.support.v4.view.InterfaceC0149j
    /* JADX INFO: renamed from: a */
    public boolean mo444a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f407a.m326b(view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0149j
    /* JADX INFO: renamed from: a */
    public boolean mo445a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f407a.m325a(viewGroup, view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0149j
    /* JADX INFO: renamed from: b */
    public void mo446b(View view, AccessibilityEvent accessibilityEvent) {
        this.f407a.mo328d(view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0149j
    /* JADX INFO: renamed from: c */
    public void mo447c(View view, AccessibilityEvent accessibilityEvent) {
        this.f407a.m327c(view, accessibilityEvent);
    }

    @Override // android.support.v4.view.InterfaceC0149j
    /* JADX INFO: renamed from: d */
    public void mo448d(View view, AccessibilityEvent accessibilityEvent) {
        this.f407a.m323a(view, accessibilityEvent);
    }
}
