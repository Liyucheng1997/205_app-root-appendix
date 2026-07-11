package com.ghosun.dict;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.ghosun.dict.c */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0473c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ AsyncTaskC0223a f1914a;

    DialogInterfaceOnClickListenerC0473c(AsyncTaskC0223a asyncTaskC0223a) {
        this.f1914a = asyncTaskC0223a;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1914a.f645a.finish();
    }
}
