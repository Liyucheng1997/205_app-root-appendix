package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0457k;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bq */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0287bq extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SuggestionListActivity f1651m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0287bq(SuggestionListActivity suggestionListActivity, Context context, boolean z) {
        super(context, z);
        this.f1651m = suggestionListActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1651m.f967c = true;
        C0457k c0457k = new C0457k();
        c0457k.m1a((String) this.f568l);
        if (c0457k.f2d != 1) {
            Toast.makeText(this.f1651m.f968d, c0457k.f3e, 0).show();
            return;
        }
        if (this.f1651m.f966b <= 0) {
            this.f1651m.f975k.m672a();
        }
        if (c0457k.f1894a == null) {
            this.f1651m.f966b = -1;
            return;
        }
        if (c0457k.f1894a.size() < 20) {
            this.f1651m.f966b = -1;
        } else {
            this.f1651m.f966b++;
        }
        this.f1651m.f975k.m681b(c0457k.f1894a);
    }
}
