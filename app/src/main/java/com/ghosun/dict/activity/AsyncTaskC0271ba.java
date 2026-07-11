package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0454h;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ba */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0271ba extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NetBookLibActivity f1622m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ C0272bb f1623n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0271ba(NetBookLibActivity netBookLibActivity, Context context, boolean z, C0272bb c0272bb) {
        super(context, z);
        this.f1622m = netBookLibActivity;
        this.f1623n = c0272bb;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1623n.f1626c = true;
        C0454h c0454h = new C0454h();
        c0454h.m1a((String) this.f568l);
        if (c0454h.f2d != 1) {
            Toast.makeText(this.f1622m.f867b, c0454h.f3e, 0).show();
            return;
        }
        if (this.f1623n.f1625b <= 0) {
            this.f1623n.f1627d.clear();
        }
        if (c0454h.f1891a == null) {
            this.f1623n.f1625b = -1;
            return;
        }
        if (c0454h.f1891a.size() < 10) {
            this.f1623n.f1625b = -1;
        } else {
            this.f1623n.f1625b++;
        }
        this.f1623n.f1627d.addAll(c0454h.f1891a);
        if (this.f1623n == this.f1622m.f876k) {
            this.f1622m.f875j.m676a(this.f1623n.f1627d);
        }
    }
}
