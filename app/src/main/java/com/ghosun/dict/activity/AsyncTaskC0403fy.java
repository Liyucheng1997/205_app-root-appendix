package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fy */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0403fy extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordMeaning f1818m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1819n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0403fy(WordMeaning wordMeaning, Context context, boolean z, String str) {
        super(context, z);
        this.f1818m = wordMeaning;
        this.f1819n = str;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() == 1) {
            this.f1818m.m1217a((byte[]) this.f568l, this.f563g, this.f1819n);
        } else {
            this.f1818m.m1217a(null, this.f563g, this.f1819n);
        }
    }
}
