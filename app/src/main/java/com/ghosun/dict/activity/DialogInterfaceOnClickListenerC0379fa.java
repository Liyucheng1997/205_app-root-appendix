package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fa */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0379fa implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1793a;

    DialogInterfaceOnClickListenerC0379fa(WordMeaning wordMeaning) {
        this.f1793a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("7AD8677D-4631-FCA3-35F1-84DCFFA1C504_not_toast", true).commit();
        this.f1793a.m1178a();
    }
}
