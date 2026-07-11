package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.s */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0438s implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ LoginActivity f1870a;

    DialogInterfaceOnClickListenerC0438s(LoginActivity loginActivity) {
        this.f1870a = loginActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putInt("FIRST_LOAD", 1).commit();
    }
}
