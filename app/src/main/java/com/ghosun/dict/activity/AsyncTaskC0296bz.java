package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0469w;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bz */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0296bz extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordByTalkTypesActivity f1662m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0296bz(WordByTalkTypesActivity wordByTalkTypesActivity, Context context, boolean z) {
        super(context, z);
        this.f1662m = wordByTalkTypesActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1662m.f1062c = true;
        C0469w c0469w = new C0469w();
        c0469w.m1a((String) this.f568l);
        if (c0469w.f2d != 1) {
            Toast.makeText(this.f1662m.f1063d, c0469w.f3e, 0).show();
            return;
        }
        if (c0469w.f1908a == null) {
            this.f1662m.f1061b = -1;
            return;
        }
        if (c0469w.f1908a.size() < 20) {
            this.f1662m.f1061b = -1;
        } else {
            this.f1662m.f1061b++;
        }
        this.f1662m.f1070k.m681b(c0469w.f1908a);
    }
}
