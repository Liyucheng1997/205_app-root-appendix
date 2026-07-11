package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fe */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0383fe implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1797a;

    DialogInterfaceOnClickListenerC0383fe(WordMeaning wordMeaning) {
        this.f1797a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1797a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1797a.f1467c = true;
        intent.putExtra("lib_name", "BBFB1744-4A9D-8705-A3A0-0F1C95076588");
        this.f1797a.startActivity(intent);
    }
}
