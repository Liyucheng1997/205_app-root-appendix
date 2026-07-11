package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0459m;
import com.ghosun.dict.p031f.C0583w;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bk */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0281bk extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ NetLibActivity f1643m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0281bk(NetLibActivity netLibActivity, Context context, boolean z) {
        super(context, z);
        this.f1643m = netLibActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0459m c0459m = new C0459m();
        c0459m.m1a((String) this.f568l);
        if (c0459m.f2d != 1) {
            Toast.makeText(this.f1643m.f893c, c0459m.f3e, 0).show();
            return;
        }
        this.f1643m.f900j.m672a();
        List listM810a = this.f1643m.f892b.m810a();
        for (int i = 0; i < c0459m.f1896a.size(); i++) {
            C0583w c0583w = (C0583w) c0459m.f1896a.get(i);
            for (int i2 = 0; i2 < listM810a.size(); i2++) {
                C0583w c0583w2 = (C0583w) listM810a.get(i2);
                if (c0583w.nd_id == c0583w2.nd_id) {
                    c0583w.state = c0583w2.state;
                    c0583w.old_version = c0583w2.nd_version;
                    break;
                }
            }
            this.f1643m.f900j.m674a(c0583w);
        }
        this.f1643m.f900j.notifyDataSetChanged();
    }
}
