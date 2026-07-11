package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0465s;
import com.ghosun.dict.p031f.C0547ad;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ct */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0317ct extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardExamActivity f1686m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0317ct(WordCardExamActivity wordCardExamActivity, Context context, boolean z) {
        super(context, z);
        this.f1686m = wordCardExamActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0465s c0465s = new C0465s();
        c0465s.m1a((String) this.f568l);
        if (c0465s.f2d != 1) {
            Toast.makeText(this.f1686m.f1144k, c0465s.f3e, 0).show();
            this.f1686m.finish();
            return;
        }
        if (c0465s.f1903a == null) {
            this.f1686m.finish();
            return;
        }
        this.f1686m.f1125D = c0465s.f1903a;
        if (this.f1686m.f1125D.questions == null || this.f1686m.f1125D.questions.size() <= 0) {
            this.f1686m.finish();
            return;
        }
        this.f1686m.f1126E = System.currentTimeMillis();
        this.f1686m.f1148o.setText(this.f1686m.f1125D.p_title);
        this.f1686m.f1153t.setText(this.f1686m.f1125D.p_content);
        if (this.f1686m.f1127F) {
            String[] strArrSplit = this.f1686m.f1128G.split(",");
            int size = this.f1686m.f1125D.questions.size();
            for (int i = 0; i < size; i++) {
                ((C0547ad) this.f1686m.f1125D.questions.get(i)).answer = Integer.parseInt(strArrSplit[i].trim()) - 1;
            }
            this.f1686m.f1157x.setVisibility(0);
            this.f1686m.f1133L = false;
            this.f1686m.f1122A.setClickable(false);
        }
        this.f1686m.m1067c();
    }
}
