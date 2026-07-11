package com.ghosun.dict.activity;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.ghosun.dict.activity.v */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0441v implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainActivity f1874a;

    DialogInterfaceOnClickListenerC0441v(MainActivity mainActivity) {
        this.f1874a = mainActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1874a.finish();
    }
}
