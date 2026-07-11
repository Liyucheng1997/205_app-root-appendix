package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fq */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0395fq implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1809a;

    DialogInterfaceOnClickListenerC0395fq(WordMeaning wordMeaning) {
        this.f1809a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("7C6A0641-8142-9626-B820-0C2A0CF0670E_not_toast", true).commit();
        this.f1809a.f1479o.loadUrl("javascript:closesentence(0)");
    }
}
