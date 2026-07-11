package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0231h;
import com.ghosun.dict.p025b.C0461o;
import com.ghosun.dict.p031f.C0584x;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bu */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0291bu extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WebReadListActivity f1656m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0291bu(WebReadListActivity webReadListActivity, Context context, boolean z) {
        super(context, z);
        this.f1656m = webReadListActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1656m.f1010c = true;
        C0461o c0461o = new C0461o();
        c0461o.m1a((String) this.f568l);
        if (c0461o.f2d != 1) {
            Toast.makeText(this.f1656m.f1011d, c0461o.f3e, 0).show();
            return;
        }
        if (this.f1656m.f1009b <= 0) {
            this.f1656m.f1018k.m672a();
        }
        if (c0461o.f1898a == null) {
            this.f1656m.f1009b = -1;
            return;
        }
        if (c0461o.f1898a.size() < 20) {
            this.f1656m.f1009b = -1;
        } else {
            this.f1656m.f1009b++;
        }
        C0231h c0231h = new C0231h(this.f1656m.f1011d);
        List listM817b = c0231h.m817b();
        for (C0584x c0584x : (Iterable<C0584x>) (Object) c0461o.f1898a) {
            if (listM817b.contains(Integer.valueOf(c0584x.gn_id))) {
                c0584x.read_type = 1;
                c0231h.m818b(c0584x);
            } else if (c0231h.m816b(c0584x.gn_id) <= 0) {
                c0231h.m815a(c0584x);
            }
            this.f1656m.f1018k.m674a(c0584x);
        }
        this.f1656m.f1018k.notifyDataSetChanged();
        MyApplication.f546b.edit().putLong("wrllastTime", System.currentTimeMillis()).commit();
    }
}
