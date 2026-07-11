package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p019e.AbstractAsyncTaskC0218b;

/* JADX INFO: renamed from: com.ghosun.dict.activity.r */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0437r extends AbstractAsyncTaskC0218b {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ImageShowActivity f1867n;

    /* JADX INFO: renamed from: o */
    private final /* synthetic */ int f1868o;

    /* JADX INFO: renamed from: p */
    private final /* synthetic */ int f1869p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0437r(ImageShowActivity imageShowActivity, Context context, String str, int i, int i2, int i3, int i4, int i5) {
        super(context, str, i, i2, i3);
        this.f1867n = imageShowActivity;
        this.f1868o = i4;
        this.f1869p = i5;
    }

    @Override // com.android.p019e.AbstractAsyncTaskC0218b
    /* JADX INFO: renamed from: b */
    public void mo744b() {
        if (this.f594c == null) {
            this.f1867n.finish();
            return;
        }
        int width = this.f594c.getWidth();
        int height = this.f594c.getHeight();
        if (width > this.f1868o || height > this.f1869p) {
            this.f594c = AbstractAsyncTaskC0218b.m733a(this.f594c, width >= height ? this.f1868o : 0, width < height ? this.f1869p : 0);
        }
        this.f1867n.f756b.setImageBitmap(this.f594c);
    }
}
