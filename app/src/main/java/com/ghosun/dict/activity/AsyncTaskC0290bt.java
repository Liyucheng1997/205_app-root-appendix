package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p025b.C0447a;
import com.p021b.p022a.C0222a;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bt */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0290bt extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ UpdatePassWordActivity f1654m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1655n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0290bt(UpdatePassWordActivity updatePassWordActivity, Context context, boolean z, String str) {
        super(context, z);
        this.f1654m = updatePassWordActivity;
        this.f1655n = str;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0447a c0447a = new C0447a();
        c0447a.m1a((String) this.f568l);
        if (c0447a.f2d != 1) {
            Toast.makeText(this.f1654m.f998b, c0447a.f3e, 0).show();
            return;
        }
        MyApplication.f617n.gu_password = this.f1655n;
        C0222a.m754a("gu_password", MyApplication.f617n.gu_password);
        this.f1654m.f999c.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1654m.f1000d.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1654m.f1001e.setText(ConstantsUI.PREF_FILE_PATH);
        Toast.makeText(this.f1654m.f998b, "成功", 0).show();
        this.f1654m.finish();
    }
}
