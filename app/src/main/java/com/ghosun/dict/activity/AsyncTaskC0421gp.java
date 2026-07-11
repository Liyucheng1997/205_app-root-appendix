package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0233j;
import com.ghosun.dict.p025b.C0471y;
import com.ghosun.dict.p031f.C0558ao;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gp */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0421gp extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordNoteAddActivity f1839m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ String f1840n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0421gp(WordNoteAddActivity wordNoteAddActivity, Context context, boolean z, String str) {
        super(context, z);
        this.f1839m = wordNoteAddActivity;
        this.f1840n = str;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0471y c0471y = new C0471y();
        c0471y.m1a((String) this.f568l);
        if (c0471y.f2d != 1) {
            Toast.makeText(this.f1839m.f1519b, c0471y.f3e, 0).show();
            return;
        }
        if (c0471y.f1910a > 0 && C0204e.m666a(this.f1839m.f1530m)) {
            C0233j c0233j = new C0233j(this.f1839m.f1519b);
            C0558ao c0558ao = new C0558ao();
            c0558ao.word_id = this.f1839m.f1531n - 1;
            c0558ao.word = this.f1839m.f1532o;
            c0558ao.nb_id = c0471y.f1910a;
            c0558ao.nb_title = this.f1840n;
            c0233j.m824a(c0558ao);
        }
        Toast.makeText(this.f1839m.f1519b, "成功", 0).show();
        this.f1839m.finish();
    }
}
