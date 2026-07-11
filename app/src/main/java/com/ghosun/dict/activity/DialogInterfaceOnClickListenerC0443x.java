package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p023a.C0234k;

/* JADX INFO: renamed from: com.ghosun.dict.activity.x */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0443x implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainSettingActivity f1876a;

    DialogInterfaceOnClickListenerC0443x(MainSettingActivity mainSettingActivity) {
        this.f1876a = mainSettingActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        new C0234k(this.f1876a.f786c).m833d();
        this.f1876a.f785b.m758b().m1416h();
    }
}
