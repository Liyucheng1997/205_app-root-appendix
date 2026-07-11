package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fu */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0399fu implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1813a;

    DialogInterfaceOnClickListenerC0399fu(WordMeaning wordMeaning) {
        this.f1813a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("9796F9A3-364A-5EAF-41C3-39AB686E1342_not_toast", true).commit();
        this.f1813a.f1479o.loadUrl("javascript:closediglossia(0)");
    }
}
