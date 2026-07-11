package com.ghosun.dict.activity;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import p000a.p001a.p005d.p006a.C0005a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ak */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0254ak extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MainSettingActivity f1601m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ Bitmap f1602n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0254ak(MainSettingActivity mainSettingActivity, Context context, boolean z, Bitmap bitmap) {
        super(context, z);
        this.f1601m = mainSettingActivity;
        this.f1602n = bitmap;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0005a c0005a = new C0005a();
        c0005a.m1a((String) this.f568l);
        if (c0005a.f2d != 1) {
            Toast.makeText(this.f1601m.f786c, c0005a.f3e, 0).show();
        } else {
            this.f1601m.m926a((View) null, String.valueOf(c0005a.f4a) + c0005a.f5b);
            this.f1601m.f795l.setImageBitmap(this.f1602n);
        }
    }
}
