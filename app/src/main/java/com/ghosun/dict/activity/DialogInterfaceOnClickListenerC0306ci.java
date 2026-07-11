package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.widget.Toast;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ci */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0306ci implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExam1Activity f1673a;

    DialogInterfaceOnClickListenerC0306ci(WordCardExam1Activity wordCardExam1Activity) {
        this.f1673a = wordCardExam1Activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Toast.makeText(this.f1673a.f1106k, "还没分享呐！", 0).show();
    }
}
