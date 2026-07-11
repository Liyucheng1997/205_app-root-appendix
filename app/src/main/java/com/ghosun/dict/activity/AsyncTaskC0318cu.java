package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0456j;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cu */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0318cu extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardExamLibActivity f1687m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0318cu(WordCardExamLibActivity wordCardExamLibActivity, Context context, boolean z) {
        super(context, z);
        this.f1687m = wordCardExamLibActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        this.f1687m.f1162c = true;
        C0456j c0456j = new C0456j();
        c0456j.m1a((String) this.f568l);
        if (c0456j.f2d != 1) {
            Toast.makeText(this.f1687m.f1163d, c0456j.f3e, 0).show();
            return;
        }
        if (this.f1687m.f1161b <= 0) {
            this.f1687m.f1171l.f1689b.clear();
        }
        if (c0456j.f1893a == null) {
            this.f1687m.f1161b = -1;
            return;
        }
        if (c0456j.f1893a.size() < 20) {
            this.f1687m.f1161b = -1;
        } else {
            this.f1687m.f1161b++;
        }
        this.f1687m.f1171l.f1689b.addAll(c0456j.f1893a);
        this.f1687m.f1171l.notifyDataSetChanged();
    }
}
