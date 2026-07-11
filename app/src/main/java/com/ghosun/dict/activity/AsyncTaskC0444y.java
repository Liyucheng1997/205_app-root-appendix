package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p025b.C0447a;
import com.p021b.p022a.C0222a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.y */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0444y extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MainSettingActivity f1877m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1878n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0444y(MainSettingActivity mainSettingActivity, Context context, boolean z, String str) {
        super(context, z);
        this.f1877m = mainSettingActivity;
        this.f1878n = str;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0447a c0447a = new C0447a();
        c0447a.m1a((String) this.f568l);
        if (c0447a.f2d != 1) {
            Toast.makeText(this.f1877m.f786c, c0447a.f3e, 0).show();
            return;
        }
        MyApplication.f617n.gu_avatar = this.f1878n;
        C0222a.m754a("gu_avatar", MyApplication.f617n.gu_avatar);
        Toast.makeText(this.f1877m.f786c, "成功", 0).show();
    }
}
