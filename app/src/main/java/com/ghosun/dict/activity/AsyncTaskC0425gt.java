package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0232i;
import com.ghosun.dict.p025b.C0462p;
import com.ghosun.dict.p031f.C0558ao;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gt */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0425gt extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordNotePersonActivity f1844m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0425gt(WordNotePersonActivity wordNotePersonActivity, Context context, boolean z) {
        super(context, z);
        this.f1844m = wordNotePersonActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1844m.f1541i = true;
        C0462p c0462p = new C0462p();
        c0462p.m1a((String) this.f568l);
        if (c0462p.f2d != 1) {
            Toast.makeText(this.f1844m.f1543k, c0462p.f3e, 0).show();
            return;
        }
        if (this.f1844m.f1540h <= 0) {
            this.f1844m.f1552t.m672a();
        }
        if (c0462p.f1899a == null) {
            this.f1844m.f1540h = -1;
            return;
        }
        if (c0462p.f1899a.size() < 10) {
            this.f1844m.f1540h = -1;
        } else {
            this.f1844m.f1540h++;
        }
        this.f1844m.f1552t.m681b(c0462p.f1899a);
        if (this.f1844m.f1540h == 0 && this.f1844m.f1536d == MyApplication.f617n.gu_id) {
            C0232i c0232i = new C0232i(this.f1844m.f1543k);
            c0232i.m822c(1);
            Iterator it = c0462p.f1899a.iterator();
            while (it.hasNext()) {
                c0232i.m820a((C0558ao) it.next(), 1);
            }
        }
    }
}
