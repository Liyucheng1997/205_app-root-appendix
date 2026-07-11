package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.widget.Toast;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cr */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0315cr implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExamActivity f1683a;

    DialogInterfaceOnClickListenerC0315cr(WordCardExamActivity wordCardExamActivity) {
        this.f1683a = wordCardExamActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Toast.makeText(this.f1683a.f1144k, "还没分享呐！", 0).show();
    }
}
