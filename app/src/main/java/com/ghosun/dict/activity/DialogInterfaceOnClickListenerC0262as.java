package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.MyApplication;

/* JADX INFO: renamed from: com.ghosun.dict.activity.as */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0262as implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ MainWordCardActivity f1610a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ int[] f1611b;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ String[] f1612c;

    DialogInterfaceOnClickListenerC0262as(MainWordCardActivity mainWordCardActivity, int[] iArr, String[] strArr) {
        this.f1610a = mainWordCardActivity;
        this.f1611b = iArr;
        this.f1612c = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        MyApplication.f546b.edit().putInt("word_count_choose_now", this.f1611b[i]).commit();
        this.f1610a.f824o.setText(this.f1612c[i]);
        dialogInterface.dismiss();
    }
}
