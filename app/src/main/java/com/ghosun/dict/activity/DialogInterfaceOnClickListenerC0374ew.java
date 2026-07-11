package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ew */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0374ew implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1788a;

    DialogInterfaceOnClickListenerC0374ew(WordMeaning wordMeaning) {
        this.f1788a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("A5B05C61-AF23-A263-B0C1-79B0A1D4B4D8", false).commit();
        this.f1788a.m1178a();
    }
}
