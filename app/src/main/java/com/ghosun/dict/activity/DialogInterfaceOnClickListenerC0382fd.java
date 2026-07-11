package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fd */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0382fd implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1796a;

    DialogInterfaceOnClickListenerC0382fd(WordMeaning wordMeaning) {
        this.f1796a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("BBFB1744-4A9D-8705-A3A0-0F1C95076588_not_toast", true).commit();
        this.f1796a.m1178a();
    }
}
