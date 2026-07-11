package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gd */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0409gd implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1826a;

    DialogInterfaceOnClickListenerC0409gd(WordMeaning wordMeaning) {
        this.f1826a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("8EAAA88D-96E6-E0B2-78ED-FEC134270C42", false).commit();
        this.f1826a.m1178a();
    }
}
