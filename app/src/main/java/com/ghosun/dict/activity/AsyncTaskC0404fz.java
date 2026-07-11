package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fz */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0404fz extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordMeaning f1820m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1821n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0404fz(WordMeaning wordMeaning, Context context, boolean z, String str) {
        super(context, z);
        this.f1820m = wordMeaning;
        this.f1821n = str;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() == 1) {
            this.f1820m.m1218b((byte[]) this.f568l, this.f563g, this.f1821n);
        } else {
            this.f1820m.m1218b(null, this.f563g, this.f1821n);
        }
    }
}
