package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p019e.AbstractAsyncTaskC0218b;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bd */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0274bd extends AbstractAsyncTaskC0218b {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AsyncTaskC0273bc f1630n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0274bd(AsyncTaskC0273bc asyncTaskC0273bc, Context context, String str, int i, int i2, int i3) {
        super(context, str, i, i2, i3);
        this.f1630n = asyncTaskC0273bc;
    }

    @Override // com.android.p019e.AbstractAsyncTaskC0218b
    /* JADX INFO: renamed from: b */
    public void mo744b() {
        if (this.f594c == null) {
            return;
        }
        this.f1630n.f1629m.f885h.setImageBitmap(this.f594c);
    }
}
