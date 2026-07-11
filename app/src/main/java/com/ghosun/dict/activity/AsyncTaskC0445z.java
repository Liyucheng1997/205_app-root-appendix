package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p025b.C0447a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.z */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0445z extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MainSettingActivity f1879m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ long f1880n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0445z(MainSettingActivity mainSettingActivity, Context context, boolean z, long j) {
        super(context, z);
        this.f1879m = mainSettingActivity;
        this.f1880n = j;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0447a c0447a = new C0447a();
        c0447a.m1a((String) this.f568l);
        if (c0447a.f2d != 1) {
            Toast.makeText(this.f1879m.f786c, c0447a.f3e, 0).show();
        } else {
            MyApplication.f546b.edit().putLong("sign_time", this.f1880n).commit();
            Toast.makeText(this.f1879m.f786c, "签到成功!", 0).show();
        }
    }
}
