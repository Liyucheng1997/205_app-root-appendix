package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fv */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0400fv implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1814a;

    DialogInterfaceOnClickListenerC0400fv(WordMeaning wordMeaning) {
        this.f1814a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1814a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1814a.f1467c = true;
        intent.putExtra("lib_name", "9796F9A3-364A-5EAF-41C3-39AB686E1342");
        this.f1814a.startActivity(intent);
    }
}
