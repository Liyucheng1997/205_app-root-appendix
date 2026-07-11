package com.android.p016c;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.android.c.c */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnCancelListenerC0212c implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogC0211b f573a;

    DialogInterfaceOnCancelListenerC0212c(DialogC0211b dialogC0211b) {
        this.f573a = dialogC0211b;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f573a.f572b.cancel(true);
    }
}
