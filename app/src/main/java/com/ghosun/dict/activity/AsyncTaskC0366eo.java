package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0237n;
import com.ghosun.dict.p025b.C0452f;
import com.ghosun.dict.p031f.C0557an;

/* JADX INFO: renamed from: com.ghosun.dict.activity.eo */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0366eo extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordInBookSectionActivity f1772m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0366eo(WordInBookSectionActivity wordInBookSectionActivity, Context context, boolean z) {
        super(context, z);
        this.f1772m = wordInBookSectionActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0452f c0452f = new C0452f();
        c0452f.m1a((String) this.f568l);
        if (c0452f.f2d != 1) {
            Toast.makeText(this.f1772m.f1446b, c0452f.f3e, 0).show();
            return;
        }
        if (c0452f.f1887a == null || c0452f.f1887a.size() <= 0) {
            return;
        }
        this.f1772m.f1454j.f1776c.addAll(c0452f.f1887a);
        this.f1772m.f1454j.notifyDataSetChanged();
        C0237n c0237n = new C0237n(this.f1772m.f1446b);
        C0557an c0557an = new C0557an();
        c0557an.f0id = this.f1772m.f1455k;
        c0557an.book_count = c0452f.f1887a.size();
        c0237n.m875c(c0557an);
    }
}
