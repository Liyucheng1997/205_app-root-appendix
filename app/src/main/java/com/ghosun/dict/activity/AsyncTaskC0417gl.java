package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0237n;
import com.ghosun.dict.p025b.C0462p;
import com.ghosun.dict.p031f.C0557an;
import com.p013a.C0201b;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gl */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0417gl extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordNoteActivity f1834m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0417gl(WordNoteActivity wordNoteActivity, Context context, boolean z) {
        super(context, z);
        this.f1834m = wordNoteActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1834m.f1499h = true;
        C0462p c0462p = new C0462p();
        c0462p.m1a((String) this.f568l);
        if (c0462p.f2d != 1) {
            Toast.makeText(this.f1834m.f1505n, c0462p.f3e, 0).show();
            return;
        }
        if (this.f1834m.f1498g <= 0) {
            this.f1834m.f1515x.m672a();
        }
        if (c0462p.f1899a == null) {
            this.f1834m.f1498g = -1;
            return;
        }
        if (c0462p.f1899a.size() < 10) {
            this.f1834m.f1498g = -1;
        } else {
            this.f1834m.f1498g++;
        }
        this.f1834m.f1515x.m681b(c0462p.f1899a);
        this.f1834m.f1495d = new C0201b().m660b();
        if (this.f1834m.f1498g < 0) {
            C0237n c0237n = new C0237n(this.f1834m.f1505n);
            C0557an c0557an = new C0557an();
            c0557an.f0id = this.f1834m.f1517z - 1;
            c0557an.note_count = this.f1834m.f1515x.getCount();
            c0237n.m874b(c0557an);
        }
    }
}
