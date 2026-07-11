package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0233j;
import com.ghosun.dict.p025b.C0447a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fw */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0401fw extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordMeaning f1815m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0401fw(WordMeaning wordMeaning, Context context, boolean z) {
        super(context, z);
        this.f1815m = wordMeaning;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        new C0447a().m1a((String) this.f568l);
        new C0233j(this.f1815m.f1472h).m825b(this.f1815m.f1458B);
        this.f1815m.f1479o.loadUrl("javascript:setNote('')");
    }
}
