package com.ghosun.dict.activity;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ae */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0248ae implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainSettingActivity f1595a;

    DialogInterfaceOnClickListenerC0248ae(MainSettingActivity mainSettingActivity) {
        this.f1595a = mainSettingActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1595a.finish();
    }
}
