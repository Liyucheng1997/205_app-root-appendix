package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p019e.AbstractAsyncTaskC0218b;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ai */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0252ai extends AbstractAsyncTaskC0218b {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MainSettingActivity f1599n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0252ai(MainSettingActivity mainSettingActivity, Context context, String str, int i, int i2, int i3) {
        super(context, str, i, i2, i3);
        this.f1599n = mainSettingActivity;
    }

    @Override // com.android.p019e.AbstractAsyncTaskC0218b
    /* JADX INFO: renamed from: b */
    public void mo744b() {
        if (this.f594c == null) {
            this.f1599n.f795l.setImageResource(R.drawable.default_photo);
        } else {
            this.f1599n.f795l.setImageBitmap(this.f594c);
        }
    }
}
