package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fl */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0390fl implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1804a;

    DialogInterfaceOnClickListenerC0390fl(WordMeaning wordMeaning) {
        this.f1804a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1804a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1804a.f1467c = true;
        intent.putExtra("lib_name", "3A5B2D17-E39A-20AC-E0A5-7DADA2575244");
        this.f1804a.startActivity(intent);
    }
}
