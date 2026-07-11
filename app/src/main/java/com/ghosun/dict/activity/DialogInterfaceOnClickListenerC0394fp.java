package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fp */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0394fp implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1808a;

    DialogInterfaceOnClickListenerC0394fp(WordMeaning wordMeaning) {
        this.f1808a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("7C6A0641-8142-9626-B820-0C2A0CF0670E", false).commit();
        this.f1808a.f1465a.m773q();
        this.f1808a.f1479o.loadUrl("javascript:closesentence(1)");
    }
}
