package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fi */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0387fi implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1801a;

    DialogInterfaceOnClickListenerC0387fi(WordMeaning wordMeaning) {
        this.f1801a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1801a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1801a.f1467c = true;
        intent.putExtra("lib_name", "3CC2C276-9346-CDBB-8387-AA355D7B1B3A");
        this.f1801a.startActivity(intent);
    }
}
