package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fk */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0389fk implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1803a;

    DialogInterfaceOnClickListenerC0389fk(WordMeaning wordMeaning) {
        this.f1803a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putBoolean("3A5B2D17-E39A-20AC-E0A5-7DADA2575244_not_toast", true).commit();
        this.f1803a.f1479o.loadUrl("javascript:closeensource(0)");
    }
}
