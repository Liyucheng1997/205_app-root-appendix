package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ez */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0377ez implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1791a;

    DialogInterfaceOnClickListenerC0377ez(WordMeaning wordMeaning) {
        this.f1791a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("7AD8677D-4631-FCA3-35F1-84DCFFA1C504", false).commit();
        this.f1791a.m1178a();
    }
}
