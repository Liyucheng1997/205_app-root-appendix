package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ey */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0376ey implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1790a;

    DialogInterfaceOnClickListenerC0376ey(WordMeaning wordMeaning) {
        this.f1790a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1790a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1790a.f1467c = true;
        intent.putExtra("lib_name", "A5B05C61-AF23-A263-B0C1-79B0A1D4B4D8");
        this.f1790a.startActivity(intent);
    }
}
