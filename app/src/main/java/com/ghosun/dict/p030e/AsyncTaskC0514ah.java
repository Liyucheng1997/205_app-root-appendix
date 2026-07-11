package com.ghosun.dict.p030e;

import android.content.Context;
import android.widget.ImageView;
import com.android.p019e.AbstractAsyncTaskC0218b;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.e.ah */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0514ah extends AbstractAsyncTaskC0218b {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ViewOnClickListenerC0512af f2096n;

    /* JADX INFO: renamed from: o */
    private final /* synthetic */ String f2097o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0514ah(ViewOnClickListenerC0512af viewOnClickListenerC0512af, Context context, String str, int i, int i2, int i3, String str2) {
        super(context, str, i, i2, i3);
        this.f2096n = viewOnClickListenerC0512af;
        this.f2097o = str2;
    }

    @Override // com.android.p019e.AbstractAsyncTaskC0218b
    /* JADX INFO: renamed from: b */
    public void mo744b() {
        ImageView imageView = (ImageView) this.f2096n.f542a.f535d.findViewWithTag(this.f2097o);
        if (imageView == null) {
            return;
        }
        if (this.f594c == null) {
            imageView.setImageResource(R.drawable.default_photo);
        } else {
            imageView.setImageBitmap(this.f594c);
        }
    }
}
