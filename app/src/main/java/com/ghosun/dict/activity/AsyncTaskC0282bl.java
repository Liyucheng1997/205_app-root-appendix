package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p025b.C0463q;
import com.ghosun.dict.p031f.C0585y;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bl */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0282bl extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NoticesActivity f1644m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0282bl(NoticesActivity noticesActivity, Context context, boolean z) {
        super(context, z);
        this.f1644m = noticesActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1644m.f903c = true;
        C0463q c0463q = new C0463q();
        c0463q.m1a((String) this.f568l);
        if (c0463q.f2d != 1) {
            Toast.makeText(this.f1644m.f904d, c0463q.f3e, 0).show();
            return;
        }
        if (this.f1644m.f902b <= 0) {
            this.f1644m.f911k.m672a();
        }
        if (this.f1644m.f902b == 0 && c0463q.f1900a != null && c0463q.f1900a.size() > 0) {
            C0585y c0585y = (C0585y) c0463q.f1900a.get(0);
            MyApplication.f546b.edit().putInt("GetNewestNotice_lastId2", c0585y.nt_id).putString("GetNewestNotice_lastTitle", c0585y.nt_title).commit();
        }
        if (c0463q.f1900a == null) {
            this.f1644m.f902b = -1;
            return;
        }
        if (c0463q.f1900a.size() < 20) {
            this.f1644m.f902b = -1;
        } else {
            this.f1644m.f902b++;
        }
        this.f1644m.f911k.m681b(c0463q.f1900a);
        MyApplication.f546b.edit().putLong("GetNewestNotice_lastTime", System.currentTimeMillis()).commit();
    }
}
