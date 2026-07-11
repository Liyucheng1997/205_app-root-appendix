package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0464r;
import com.ghosun.dict.p027d.C0499e;
import com.ghosun.dict.p031f.C0547ad;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ck */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0308ck extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardExam1Activity f1676m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0308ck(WordCardExam1Activity wordCardExam1Activity, Context context, boolean z) {
        super(context, z);
        this.f1676m = wordCardExam1Activity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0464r c0464r = new C0464r();
        c0464r.m1a((String) this.f568l);
        if (c0464r.f2d != 1) {
            Toast.makeText(this.f1676m.f1106k, c0464r.f3e, 0).show();
            this.f1676m.finish();
            return;
        }
        if (c0464r.f1901a == null) {
            this.f1676m.finish();
            return;
        }
        this.f1676m.f1086D = c0464r.f1901a;
        if (this.f1676m.f1086D.questions == null || this.f1676m.f1086D.questions.size() <= 0) {
            this.f1676m.finish();
            return;
        }
        if (c0464r.f1902b == null || c0464r.f1902b.size() <= 0) {
            this.f1676m.finish();
            return;
        }
        C0499e c0499eM759c = this.f1676m.f1096a.m759c();
        int size = this.f1676m.f1086D.questions.size();
        this.f1676m.f1095M = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            i2++;
            int[] iArrM1383a = c0499eM759c.m1383a(i2);
            if (iArrM1383a[2] != c0499eM759c.f2039b) {
                this.f1676m.f1095M[i] = iArrM1383a[2];
                i++;
            }
        }
        this.f1676m.f1087E = System.currentTimeMillis();
        this.f1676m.f1110o.setText(this.f1676m.f1086D.p_title);
        this.f1676m.f1115t.setText(this.f1676m.f1086D.p_content);
        if (this.f1676m.f1088F) {
            String[] strArrSplit = this.f1676m.f1089G.split(",");
            int size2 = this.f1676m.f1086D.questions.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((C0547ad) this.f1676m.f1086D.questions.get(i3)).answer = Integer.parseInt(strArrSplit[i3].trim()) - 1;
            }
            this.f1676m.f1119x.setVisibility(0);
            this.f1676m.f1094L = false;
            this.f1676m.f1083A.setClickable(false);
        }
        this.f1676m.m1025a(c0464r.f1902b);
    }
}
