package com.ghosun.dict.activity;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ag */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0250ag implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogInterfaceOnClickListenerC0249af f1597a;

    DialogInterfaceOnClickListenerC0250ag(DialogInterfaceOnClickListenerC0249af dialogInterfaceOnClickListenerC0249af) {
        this.f1597a = dialogInterfaceOnClickListenerC0249af;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1597a.f1596a.finish();
    }
}
