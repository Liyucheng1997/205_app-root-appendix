package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fj */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0388fj implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1802a;

    DialogInterfaceOnClickListenerC0388fj(WordMeaning wordMeaning) {
        this.f1802a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("3A5B2D17-E39A-20AC-E0A5-7DADA2575244", false).commit();
        this.f1802a.f1465a.m776t();
        this.f1802a.f1479o.loadUrl("javascript:closeensource(1)");
    }
}
