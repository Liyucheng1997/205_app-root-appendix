package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.p021b.p022a.C0222a;
import p000a.p001a.p005d.p007b.C0006a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.t */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0439t extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoginActivity f1871m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1872n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0439t(LoginActivity loginActivity, Context context, boolean z, String str) {
        super(context, z);
        this.f1871m = loginActivity;
        this.f1872n = str;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0006a c0006a = new C0006a();
        c0006a.m1a((String) this.f568l);
        if (c0006a.f2d != 1) {
            Toast.makeText(this.f1871m.f758b, c0006a.f3e, 0).show();
            return;
        }
        MyApplication.f617n.gu_password = this.f1872n;
        C0222a.m754a("gu_password", this.f1872n);
        MyApplication.f617n.setValues(c0006a.f8c, "gu_id,gu_type,gu_avatar,gu_login_name,gu_real_name,gu_bcode,gu_mobile,gu_gender");
        C0222a.m751a(MyApplication.f617n, "gu_id,gu_type,gu_avatar,gu_login_name,gu_real_name,gu_bcode,gu_mobile,gu_gender");
        this.f1871m.finish();
    }
}
