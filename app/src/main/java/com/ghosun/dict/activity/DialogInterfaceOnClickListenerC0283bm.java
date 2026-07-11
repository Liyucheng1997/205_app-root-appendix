package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bm */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0283bm implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ RegisterActivity f1645a;

    DialogInterfaceOnClickListenerC0283bm(RegisterActivity registerActivity) {
        this.f1645a = registerActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putInt("FIRST_LOAD", 1).commit();
    }
}
