package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fh */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0386fh implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1800a;

    DialogInterfaceOnClickListenerC0386fh(WordMeaning wordMeaning) {
        this.f1800a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("3CC2C276-9346-CDBB-8387-AA355D7B1B3A_not_toast", true).commit();
        this.f1800a.f1479o.loadUrl("javascript:closechsource(0)");
    }
}
