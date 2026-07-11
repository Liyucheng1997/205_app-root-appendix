package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fm */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0391fm implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1805a;

    DialogInterfaceOnClickListenerC0391fm(WordMeaning wordMeaning) {
        this.f1805a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("D8822D57-9E34-B9E4-C35B-85D05284D810", false).commit();
        this.f1805a.f1465a.m772p();
        this.f1805a.f1479o.loadUrl("javascript:closeetymonline(1)");
    }
}
