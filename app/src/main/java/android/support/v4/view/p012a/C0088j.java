package android.support.v4.view.p012a;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: android.support.v4.view.a.j */
/* JADX INFO: loaded from: classes.dex */
class C0088j implements InterfaceC0092n {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0085g f380a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C0087i f381b;

    C0088j(C0087i c0087i, C0085g c0085g) {
        this.f381b = c0087i;
        this.f380a = c0085g;
    }

    @Override // android.support.v4.view.p012a.InterfaceC0092n
    /* JADX INFO: renamed from: a */
    public Object mo344a(int i) {
        C0079a c0079aM339a = this.f380a.m339a(i);
        if (c0079aM339a == null) {
            return null;
        }
        return c0079aM339a.m329a();
    }

    @Override // android.support.v4.view.p012a.InterfaceC0092n
    /* JADX INFO: renamed from: a */
    public List mo345a(String str, int i) {
        List listM341a = this.f380a.m341a(str, i);
        ArrayList arrayList = new ArrayList();
        int size = listM341a.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((C0079a) listM341a.get(i2)).m329a());
        }
        return arrayList;
    }

    @Override // android.support.v4.view.p012a.InterfaceC0092n
    /* JADX INFO: renamed from: a */
    public boolean mo346a(int i, int i2, Bundle bundle) {
        return this.f380a.m342a(i, i2, bundle);
    }
}
