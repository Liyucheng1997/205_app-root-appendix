package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p031f.C0583w;

/* JADX INFO: renamed from: com.ghosun.dict.activity.b */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0270b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DownLibActivity f1620a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0583w f1621b;

    DialogInterfaceOnClickListenerC0270b(DownLibActivity downLibActivity, C0583w c0583w) {
        this.f1620a = downLibActivity;
        this.f1621b = c0583w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1621b.isInit = !this.f1621b.isInit;
        this.f1620a.f686i.notifyDataSetChanged();
        MyApplication.f546b.edit().putBoolean(this.f1621b.nd_code, this.f1621b.isInit).commit();
        if (this.f1621b.isInit) {
            MyApplication.f546b.edit().putBoolean(String.valueOf(this.f1621b.nd_code) + "_not_toast", false).commit();
        }
    }
}
