package com.ghosun.ecreader.activity;

import android.content.Context;
import com.android.p019e.AbstractAsyncTaskC0218b;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.a */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0590a extends AbstractAsyncTaskC0218b {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ContentsActivity f2384n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0590a(ContentsActivity contentsActivity, Context context, String str, int i, int i2, int i3) {
        super(context, str, i, i2, i3);
        this.f2384n = contentsActivity;
    }

    @Override // com.android.p019e.AbstractAsyncTaskC0218b
    /* JADX INFO: renamed from: b */
    public void mo744b() {
        if (this.f594c == null) {
            this.f2384n.f2308g.setImageResource(R.drawable.bookdefault);
        } else {
            this.f2384n.f2308g.setImageBitmap(this.f594c);
        }
    }
}
