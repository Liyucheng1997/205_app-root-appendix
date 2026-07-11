package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p031f.C0547ad;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cq */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0314cq implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExamActivity f1682a;

    DialogInterfaceOnClickListenerC0314cq(WordCardExamActivity wordCardExamActivity) {
        this.f1682a = wordCardExamActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1682a.f1126E = System.currentTimeMillis() - this.f1682a.f1126E;
        StringBuffer stringBuffer = new StringBuffer();
        int size = this.f1682a.f1125D.questions.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            C0547ad c0547ad = (C0547ad) this.f1682a.f1125D.questions.get(i2);
            String strValueOf = String.valueOf(c0547ad.answer + 1);
            int i4 = !C0204e.m665a(strValueOf, c0547ad.q_answer) ? i3 + 1 : i3;
            stringBuffer.append(",");
            stringBuffer.append(strValueOf);
            i2++;
            i3 = i4;
        }
        this.f1682a.m1060a(stringBuffer.substring(1), i3);
        this.f1682a.f1133L = false;
        this.f1682a.f1122A.setClickable(false);
    }
}
