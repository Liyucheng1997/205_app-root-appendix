package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.em */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0364em extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardWebActivity f1769m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1770n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0364em(WordCardWebActivity wordCardWebActivity, Context context, boolean z, String str) {
        super(context, z);
        this.f1769m = wordCardWebActivity;
        this.f1770n = str;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() == 1) {
            this.f1769m.m1170a((byte[]) this.f568l, this.f563g, this.f1770n);
        } else {
            this.f1769m.m1170a(null, this.f563g, this.f1770n);
        }
    }
}
