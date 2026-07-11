package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0233j;
import com.ghosun.dict.p025b.C0462p;
import com.ghosun.dict.p031f.C0558ao;
import com.p013a.C0201b;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gm */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0418gm extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordNoteActivity f1835m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0418gm(WordNoteActivity wordNoteActivity, Context context, boolean z) {
        super(context, z);
        this.f1835m = wordNoteActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1835m.f1503l = true;
        C0462p c0462p = new C0462p();
        c0462p.m1a((String) this.f568l);
        if (c0462p.f2d != 1) {
            Toast.makeText(this.f1835m.f1505n, c0462p.f3e, 0).show();
            return;
        }
        if (this.f1835m.f1502k <= 0) {
            this.f1835m.f1516y.m672a();
        }
        if (c0462p.f1899a == null) {
            this.f1835m.f1502k = -1;
            return;
        }
        if (c0462p.f1899a.size() < 10) {
            this.f1835m.f1502k = -1;
        } else {
            this.f1835m.f1502k++;
        }
        this.f1835m.f1516y.m681b(c0462p.f1899a);
        this.f1835m.f1495d = new C0201b().m660b();
        if (c0462p.f1899a.size() > 0) {
            C0558ao c0558ao = (C0558ao) c0462p.f1899a.get(0);
            c0558ao.word_id = this.f1835m.f1517z - 1;
            c0558ao.word = this.f1835m.f1491A;
            new C0233j(this.f1835m.f1505n).m824a(c0558ao);
        }
    }
}
