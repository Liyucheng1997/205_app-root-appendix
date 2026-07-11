package com.ghosun.dict.activity;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.ghosun.dict.activity.w */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0442w implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainActivity f1875a;

    DialogInterfaceOnClickListenerC0442w(MainActivity mainActivity) {
        this.f1875a = mainActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1875a.finish();
    }
}
