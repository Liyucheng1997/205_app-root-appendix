package com.ghosun.dict.activity;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ac */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0246ac implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainSettingActivity f1593a;

    DialogInterfaceOnClickListenerC0246ac(MainSettingActivity mainSettingActivity) {
        this.f1593a = mainSettingActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        new C0247ad(this).start();
    }
}
