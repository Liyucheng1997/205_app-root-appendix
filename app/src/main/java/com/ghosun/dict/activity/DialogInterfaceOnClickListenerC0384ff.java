package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ff */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0384ff implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1798a;

    DialogInterfaceOnClickListenerC0384ff(WordMeaning wordMeaning) {
        this.f1798a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("3CC2C276-9346-CDBB-8387-AA355D7B1B3A", false).commit();
        this.f1798a.f1465a.m766j();
        this.f1798a.f1479o.loadUrl("javascript:closechsource(1)");
    }
}
