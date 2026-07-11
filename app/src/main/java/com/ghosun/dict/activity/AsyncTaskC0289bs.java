package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0447a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bs */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0289bs extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ UpSuggestionActivity f1653m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0289bs(UpSuggestionActivity upSuggestionActivity, Context context, boolean z) {
        super(context, z);
        this.f1653m = upSuggestionActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0447a c0447a = new C0447a();
        c0447a.m1a((String) this.f568l);
        if (c0447a.f2d != 1) {
            Toast.makeText(this.f1653m.f989b, c0447a.f3e, 0).show();
        } else {
            Toast.makeText(this.f1653m.f989b, "成功", 0).show();
            this.f1653m.finish();
        }
    }
}
