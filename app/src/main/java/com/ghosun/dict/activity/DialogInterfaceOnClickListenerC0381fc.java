package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fc */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0381fc implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1795a;

    DialogInterfaceOnClickListenerC0381fc(WordMeaning wordMeaning) {
        this.f1795a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("BBFB1744-4A9D-8705-A3A0-0F1C95076588", false).commit();
        this.f1795a.m1178a();
    }
}
