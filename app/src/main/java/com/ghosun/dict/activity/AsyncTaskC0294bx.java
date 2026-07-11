package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bx */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0294bx extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WebReader f1659m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0294bx(WebReader webReader, Context context, boolean z) {
        super(context, z);
        this.f1659m = webReader;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        try {
            this.f1659m.m1002a((String) this.f568l, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
