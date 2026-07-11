package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ex */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0375ex implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1789a;

    DialogInterfaceOnClickListenerC0375ex(WordMeaning wordMeaning) {
        this.f1789a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("A5B05C61-AF23-A263-B0C1-79B0A1D4B4D8_not_toast", true).commit();
        this.f1789a.m1178a();
    }
}
