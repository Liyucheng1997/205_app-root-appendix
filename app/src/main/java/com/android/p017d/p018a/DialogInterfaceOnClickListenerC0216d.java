package com.android.p017d.p018a;

import android.content.DialogInterface;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.android.d.a.d */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0216d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0214b f584a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ String f585b;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ String f586c;

    /* JADX INFO: renamed from: d */
    private final /* synthetic */ Bitmap f587d;

    /* JADX INFO: renamed from: e */
    private final /* synthetic */ String f588e;

    /* JADX INFO: renamed from: f */
    private final /* synthetic */ String f589f;

    DialogInterfaceOnClickListenerC0216d(C0214b c0214b, String str, String str2, Bitmap bitmap, String str3, String str4) {
        this.f584a = c0214b;
        this.f585b = str;
        this.f586c = str2;
        this.f587d = bitmap;
        this.f588e = str3;
        this.f589f = str4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f584a.m725a(this.f585b, this.f586c, this.f587d, this.f588e, i != 0, this.f589f);
        dialogInterface.dismiss();
    }
}
