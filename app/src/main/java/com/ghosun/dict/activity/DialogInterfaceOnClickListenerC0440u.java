package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.u */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0440u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainActivity f1873a;

    DialogInterfaceOnClickListenerC0440u(MainActivity mainActivity) {
        this.f1873a = mainActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putInt("FIRST_LOAD", 1).commit();
    }
}
