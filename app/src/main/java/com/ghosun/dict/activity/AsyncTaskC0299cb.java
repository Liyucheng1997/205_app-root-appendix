package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0238o;
import com.ghosun.dict.p025b.C0470x;
import com.ghosun.dict.p031f.C0561ar;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cb */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0299cb extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordByTalksActivity f1666m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0299cb(WordByTalksActivity wordByTalksActivity, Context context, boolean z) {
        super(context, z);
        this.f1666m = wordByTalksActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1666m.f1074d = true;
        C0470x c0470x = new C0470x();
        c0470x.m1a((String) this.f568l);
        if (c0470x.f2d != 1) {
            Toast.makeText(this.f1666m.f1075e, c0470x.f3e, 0).show();
            return;
        }
        if (this.f1666m.f1073c <= 0) {
            this.f1666m.f1082l.m672a();
        }
        if (c0470x.f1909a == null) {
            this.f1666m.f1073c = -1;
            return;
        }
        if (c0470x.f1909a.size() < 20) {
            this.f1666m.f1073c = -1;
        } else {
            this.f1666m.f1073c++;
        }
        C0238o c0238o = new C0238o(this.f1666m.f1075e);
        List listM876a = c0238o.m876a();
        for (C0561ar c0561ar : (Iterable<C0561ar>) (Object) c0470x.f1909a) {
            if (listM876a.contains(Integer.valueOf(c0561ar.a_id))) {
                c0561ar.read_type = 1;
                c0238o.m880b(c0561ar);
            } else if (c0238o.m881c(c0561ar.a_id) <= 0) {
                c0238o.m877a(c0561ar);
            }
            this.f1666m.f1082l.m674a(c0561ar);
        }
        this.f1666m.f1082l.notifyDataSetChanged();
        MyApplication.f546b.edit().putLong("WxArticlelastTime", System.currentTimeMillis()).commit();
    }
}
