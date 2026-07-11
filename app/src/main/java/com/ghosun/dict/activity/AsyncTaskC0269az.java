package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0232i;
import com.ghosun.dict.p025b.C0462p;
import com.ghosun.dict.p031f.C0558ao;
import com.p013a.C0201b;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ghosun.dict.activity.az */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0269az extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MainWordNoteActivity f1619m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0269az(MainWordNoteActivity mainWordNoteActivity, Context context, boolean z) {
        super(context, z);
        this.f1619m = mainWordNoteActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1619m.f857h = true;
        C0462p c0462p = new C0462p();
        c0462p.m1a((String) this.f568l);
        if (c0462p.f2d != 1) {
            Toast.makeText(this.f1619m.f858i, c0462p.f3e, 0).show();
            return;
        }
        if (this.f1619m.f856g <= 0) {
            this.f1619m.f865p.m672a();
        }
        if (c0462p.f1899a == null) {
            this.f1619m.f856g = -1;
            return;
        }
        if (this.f1619m.f856g == 0) {
            C0232i c0232i = new C0232i(this.f1619m.f858i);
            c0232i.m822c(0);
            Iterator it = c0462p.f1899a.iterator();
            while (it.hasNext()) {
                c0232i.m820a((C0558ao) it.next(), 0);
            }
        }
        if (c0462p.f1899a.size() < 10) {
            this.f1619m.f856g = -1;
        } else {
            this.f1619m.f856g++;
        }
        this.f1619m.f865p.m681b(c0462p.f1899a);
        this.f1619m.f854e = new C0201b().m660b();
    }
}
