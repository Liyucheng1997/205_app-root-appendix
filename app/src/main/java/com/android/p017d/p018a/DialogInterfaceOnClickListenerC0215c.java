package com.android.p017d.p018a;

import android.content.DialogInterface;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.android.d.a.c */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0215c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0214b f578a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ String f579b;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ String[] f580c;

    /* JADX INFO: renamed from: d */
    private final /* synthetic */ Bitmap f581d;

    /* JADX INFO: renamed from: e */
    private final /* synthetic */ String[] f582e;

    /* JADX INFO: renamed from: f */
    private final /* synthetic */ String f583f;

    DialogInterfaceOnClickListenerC0215c(C0214b c0214b, String str, String[] strArr, Bitmap bitmap, String[] strArr2, String str2) {
        this.f578a = c0214b;
        this.f579b = str;
        this.f580c = strArr;
        this.f581d = bitmap;
        this.f582e = strArr2;
        this.f583f = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f578a.m725a(this.f579b, this.f580c[i], this.f581d, this.f582e[i], i != 0, this.f583f);
        dialogInterface.dismiss();
    }
}
