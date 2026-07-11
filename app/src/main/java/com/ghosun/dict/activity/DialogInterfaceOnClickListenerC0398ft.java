package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ft */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0398ft implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1812a;

    DialogInterfaceOnClickListenerC0398ft(WordMeaning wordMeaning) {
        this.f1812a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("9796F9A3-364A-5EAF-41C3-39AB686E1342", false).commit();
        this.f1812a.f1465a.m775s();
        this.f1812a.f1479o.loadUrl("javascript:closediglossia(1)");
    }
}
