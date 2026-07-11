package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0447a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cs */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0316cs extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardExamActivity f1684m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ int f1685n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0316cs(WordCardExamActivity wordCardExamActivity, Context context, boolean z, int i) {
        super(context, z);
        this.f1684m = wordCardExamActivity;
        this.f1685n = i;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0447a c0447a = new C0447a();
        c0447a.m1a((String) this.f568l);
        if (c0447a.f2d != 1) {
            Toast.makeText(this.f1684m.f1144k, c0447a.f3e, 0).show();
            return;
        }
        this.f1684m.f1157x.setVisibility(0);
        this.f1684m.f1127F = true;
        this.f1684m.m1055a();
        this.f1684m.m1068d();
        this.f1684m.m1063b(this.f1685n);
    }
}
