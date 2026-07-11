package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p025b.C0447a;
import com.p021b.p022a.C0222a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bn */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0284bn extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ RegisterActivity f1646m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1647n;

    /* JADX INFO: renamed from: o */
    private final /* synthetic */ String f1648o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0284bn(RegisterActivity registerActivity, Context context, boolean z, String str, String str2) {
        super(context, z);
        this.f1646m = registerActivity;
        this.f1647n = str;
        this.f1648o = str2;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0447a c0447a = new C0447a();
        c0447a.m1a((String) this.f568l);
        if (c0447a.f2d != 1) {
            Toast.makeText(this.f1646m.f913b, c0447a.f3e, 0).show();
            return;
        }
        MyApplication.f617n.gu_login_name = this.f1647n;
        MyApplication.f617n.gu_password = this.f1648o;
        C0222a.m754a("gu_login_name", this.f1647n);
        C0222a.m754a("gu_password", this.f1648o);
        Toast.makeText(this.f1646m.f913b, "注册成功", 0).show();
        this.f1646m.finish();
    }
}
