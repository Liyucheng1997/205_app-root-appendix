package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ge */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0410ge implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1827a;

    DialogInterfaceOnClickListenerC0410ge(WordMeaning wordMeaning) {
        this.f1827a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("8EAAA88D-96E6-E0B2-78ED-FEC134270C42_not_toast", true).commit();
        this.f1827a.m1178a();
    }
}
