package com.ghosun.ecreader.p033b;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0227d;
import com.ghosun.ecreader.p034c.C0612a;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.h */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0610h extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DialogC0607e f2445m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0610h(DialogC0607e dialogC0607e, Context context, boolean z) {
        super(context, z);
        this.f2445m = dialogC0607e;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0612a c0612a = new C0612a();
        c0612a.m1a((String) this.f568l);
        if (c0612a.f2d != 1) {
            Toast.makeText(this.f2445m.f2420c, c0612a.f3e, 0).show();
            return;
        }
        c0612a.f2447a.book_id = this.f2445m.f2421d.f2265k.f0id;
        C0227d c0227d = new C0227d(this.f2445m.f2420c);
        if (c0227d.m799c(c0612a.f2447a.character_id) > 0) {
            c0227d.m798b(c0612a.f2447a);
        } else {
            c0227d.m796a(c0612a.f2447a);
        }
        c0227d.close();
    }
}
