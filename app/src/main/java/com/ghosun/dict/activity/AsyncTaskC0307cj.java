package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0447a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cj */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0307cj extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardExam1Activity f1674m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ int f1675n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0307cj(WordCardExam1Activity wordCardExam1Activity, Context context, boolean z, int i) {
        super(context, z);
        this.f1674m = wordCardExam1Activity;
        this.f1675n = i;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0447a c0447a = new C0447a();
        c0447a.m1a((String) this.f568l);
        if (c0447a.f2d != 1) {
            Toast.makeText(this.f1674m.f1106k, c0447a.f3e, 0).show();
            return;
        }
        this.f1674m.f1119x.setVisibility(0);
        this.f1674m.f1088F = true;
        this.f1674m.m1017a();
        this.f1674m.m1033c();
        this.f1674m.m1029b(this.f1675n);
    }
}
