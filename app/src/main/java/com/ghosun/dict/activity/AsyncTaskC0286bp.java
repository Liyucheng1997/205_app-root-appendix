package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0467u;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bp */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0286bp extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SentenceListActivity f1650m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0286bp(SentenceListActivity sentenceListActivity, Context context, boolean z) {
        super(context, z);
        this.f1650m = sentenceListActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0467u c0467u = new C0467u();
        c0467u.m1a((String) this.f568l);
        if (c0467u.f2d != 1) {
            Toast.makeText(this.f1650m.f957d, c0467u.f3e, 0).show();
            this.f1650m.finish();
        } else if (c0467u.f1906a != null) {
            this.f1650m.f964k.m676a(c0467u.f1906a);
        }
    }
}
