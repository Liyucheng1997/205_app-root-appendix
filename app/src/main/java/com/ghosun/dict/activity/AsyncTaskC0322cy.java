package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0455i;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cy */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0322cy extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardExamRecordListActivity f1696m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0322cy(WordCardExamRecordListActivity wordCardExamRecordListActivity, Context context, boolean z) {
        super(context, z);
        this.f1696m = wordCardExamRecordListActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1696m.f1174c = true;
        C0455i c0455i = new C0455i();
        c0455i.m1a((String) this.f568l);
        if (c0455i.f2d != 1) {
            Toast.makeText(this.f1696m.f1175d, c0455i.f3e, 0).show();
            return;
        }
        if (this.f1696m.f1173b <= 0) {
            this.f1696m.f1182k.m672a();
        }
        if (c0455i.f1892a == null) {
            this.f1696m.f1173b = -1;
            return;
        }
        if (c0455i.f1892a.size() < 20) {
            this.f1696m.f1173b = -1;
        } else {
            this.f1696m.f1173b++;
        }
        this.f1696m.f1182k.m681b(c0455i.f1892a);
    }
}
