package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0458l;

/* JADX INFO: renamed from: com.ghosun.dict.activity.da */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0325da extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardJiaoCaiDownLoadActivity f1701m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0325da(WordCardJiaoCaiDownLoadActivity wordCardJiaoCaiDownLoadActivity, Context context, boolean z) {
        super(context, z);
        this.f1701m = wordCardJiaoCaiDownLoadActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1701m.f1195c = true;
        C0458l c0458l = new C0458l();
        c0458l.m1a((String) this.f568l);
        if (c0458l.f2d != 1) {
            Toast.makeText(this.f1701m.f1196d, c0458l.f3e, 0).show();
            return;
        }
        if (this.f1701m.f1194b <= 0) {
            this.f1701m.f1204l.f1704c.clear();
        }
        if (c0458l.f1895a == null) {
            this.f1701m.f1194b = -1;
            return;
        }
        if (c0458l.f1895a.size() < 20) {
            this.f1701m.f1194b = -1;
        } else {
            this.f1701m.f1194b++;
        }
        this.f1701m.f1204l.f1704c.addAll(c0458l.f1895a);
        this.f1701m.f1204l.notifyDataSetChanged();
    }
}
