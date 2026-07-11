package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.R;
import com.ghosun.dict.p025b.C0451e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bc */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0273bc extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NetBookLibDownActivity f1629m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0273bc(NetBookLibDownActivity netBookLibDownActivity, Context context, boolean z) {
        super(context, z);
        this.f1629m = netBookLibDownActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0451e c0451e = new C0451e();
        c0451e.m1a((String) this.f568l);
        new AsyncTaskC0274bd(this, this.f1629m.f879b, c0451e.f1886a.b_image, this.f1629m.getResources().getDimensionPixelSize(R.dimen.netbooklibdown_w), this.f1629m.getResources().getDimensionPixelSize(R.dimen.netbooklibdown_h), 0).m740a();
        this.f1629m.f889l.append(c0451e.f1886a.b_desc);
    }
}
