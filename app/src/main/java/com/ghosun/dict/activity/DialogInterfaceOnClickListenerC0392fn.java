package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fn */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0392fn implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1806a;

    DialogInterfaceOnClickListenerC0392fn(WordMeaning wordMeaning) {
        this.f1806a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("D8822D57-9E34-B9E4-C35B-85D05284D810_not_toast", true).commit();
        this.f1806a.f1479o.loadUrl("javascript:closeetymonline(0)");
    }
}
