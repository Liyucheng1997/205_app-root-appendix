package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;

/* JADX INFO: renamed from: com.ghosun.dict.activity.n */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0433n extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ GrammerActivity f1857m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0433n(GrammerActivity grammerActivity, Context context, boolean z) {
        super(context, z);
        this.f1857m = grammerActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        System.out.println((String) this.f568l);
        C0432m c0432m = new C0432m();
        c0432m.m1a((String) this.f568l);
        if (c0432m.f2d != 1) {
            Toast.makeText(this.f1857m.f746b, c0432m.f3e, 0).show();
        } else {
            if (c0432m.f1856b == null || c0432m.f1856b.size() <= 0) {
                return;
            }
            this.f1857m.f754j.f1859b.addAll(c0432m.f1856b);
            this.f1857m.f754j.notifyDataSetChanged();
        }
    }
}
