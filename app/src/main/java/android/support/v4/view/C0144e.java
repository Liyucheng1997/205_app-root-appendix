package android.support.v4.view;

import android.os.Bundle;
import android.support.v4.view.p012a.C0085g;
import android.view.View;

/* JADX INFO: renamed from: android.support.v4.view.e */
/* JADX INFO: loaded from: classes.dex */
class C0144e extends C0119b {
    C0144e() {
    }

    @Override // android.support.v4.view.C0146g, android.support.v4.view.InterfaceC0143d
    /* JADX INFO: renamed from: a */
    public C0085g mo449a(Object obj, View view) {
        Object objM470a = C0150k.m470a(obj, view);
        if (objM470a != null) {
            return new C0085g(objM470a);
        }
        return null;
    }

    @Override // android.support.v4.view.C0119b, android.support.v4.view.C0146g, android.support.v4.view.InterfaceC0143d
    /* JADX INFO: renamed from: a */
    public Object mo417a(C0078a c0078a) {
        return C0150k.m469a(new C0145f(this, c0078a));
    }

    @Override // android.support.v4.view.C0146g, android.support.v4.view.InterfaceC0143d
    /* JADX INFO: renamed from: a */
    public boolean mo450a(Object obj, View view, int i, Bundle bundle) {
        return C0150k.m471a(obj, view, i, bundle);
    }
}
