package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p023a.C0236m;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ab */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0245ab implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainSettingActivity f1592a;

    DialogInterfaceOnClickListenerC0245ab(MainSettingActivity mainSettingActivity) {
        this.f1592a = mainSettingActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        new C0236m(this.f1592a.f786c).m869c();
        this.f1592a.f785b.m758b().m1417i();
    }
}
