package android.support.v4.view.p012a;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: android.support.v4.view.a.m */
/* JADX INFO: loaded from: classes.dex */
final class C0091m extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InterfaceC0092n f382a;

    C0091m(InterfaceC0092n interfaceC0092n) {
        this.f382a = interfaceC0092n;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        return (AccessibilityNodeInfo) this.f382a.mo344a(i);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public List findAccessibilityNodeInfosByText(String str, int i) {
        return this.f382a.mo345a(str, i);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i, int i2, Bundle bundle) {
        return this.f382a.mo346a(i, i2, bundle);
    }
}
