package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0466t;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bo */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0285bo extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ScoreListActivity f1649m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0285bo(ScoreListActivity scoreListActivity, Context context, boolean z) {
        super(context, z);
        this.f1649m = scoreListActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1649m.f945c = true;
        C0466t c0466t = new C0466t();
        c0466t.m1a((String) this.f568l);
        if (c0466t.f2d != 1) {
            Toast.makeText(this.f1649m.f946d, c0466t.f3e, 0).show();
            return;
        }
        this.f1649m.f949g.append(String.valueOf(c0466t.f1904a));
        if (this.f1649m.f944b <= 0) {
            this.f1649m.f953k.m672a();
        }
        if (c0466t.f1905b == null) {
            this.f1649m.f944b = -1;
            return;
        }
        if (c0466t.f1905b.size() < 10) {
            this.f1649m.f944b = -1;
        } else {
            this.f1649m.f944b++;
        }
        this.f1649m.f953k.m681b(c0466t.f1905b);
    }
}
