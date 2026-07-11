package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p031f.C0547ad;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ch */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0305ch implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExam1Activity f1672a;

    DialogInterfaceOnClickListenerC0305ch(WordCardExam1Activity wordCardExam1Activity) {
        this.f1672a = wordCardExam1Activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1672a.f1087E = System.currentTimeMillis() - this.f1672a.f1087E;
        StringBuffer stringBuffer = new StringBuffer();
        int size = this.f1672a.f1086D.questions.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            C0547ad c0547ad = (C0547ad) this.f1672a.f1086D.questions.get(i2);
            String strValueOf = String.valueOf(c0547ad.answer + 1);
            int i4 = !C0204e.m665a(strValueOf, c0547ad.q_answer) ? i3 + 1 : i3;
            stringBuffer.append(",");
            stringBuffer.append(strValueOf);
            i2++;
            i3 = i4;
        }
        this.f1672a.m1024a(stringBuffer.substring(1), i3);
        this.f1672a.f1094L = false;
        this.f1672a.f1083A.setClickable(false);
    }
}
