package com.ghosun.dict.p030e;

import android.content.Context;
import android.widget.ImageView;
import com.android.p019e.AbstractAsyncTaskC0218b;

/* JADX INFO: renamed from: com.ghosun.dict.e.aj */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0516aj extends AbstractAsyncTaskC0218b {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C0515ai f2103n;

    /* JADX INFO: renamed from: o */
    private final /* synthetic */ String f2104o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0516aj(C0515ai c0515ai, Context context, String str, int i, int i2, int i3, String str2) {
        super(context, str, i, i2, i3);
        this.f2103n = c0515ai;
        this.f2104o = str2;
    }

    @Override // com.android.p019e.AbstractAsyncTaskC0218b
    /* JADX INFO: renamed from: b */
    public void mo744b() {
        ImageView imageView = (ImageView) this.f2103n.f542a.f535d.findViewWithTag(this.f2104o);
        if (imageView == null || this.f594c == null) {
            return;
        }
        imageView.setImageBitmap(this.f594c);
    }
}
