package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p031f.C0582v;

/* JADX INFO: renamed from: com.ghosun.dict.activity.be */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0275be implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ NetBookLibDownActivity f1631a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0582v f1632b;

    DialogInterfaceOnClickListenerC0275be(NetBookLibDownActivity netBookLibDownActivity, C0582v c0582v) {
        this.f1631a = netBookLibDownActivity;
        this.f1632b = c0582v;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1631a.m966b(this.f1632b);
        dialogInterface.dismiss();
    }
}
