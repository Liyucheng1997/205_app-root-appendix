package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fs */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0397fs implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1811a;

    DialogInterfaceOnClickListenerC0397fs(WordMeaning wordMeaning) {
        this.f1811a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1811a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1811a.f1467c = true;
        intent.putExtra("lib_name", "7C6A0641-8142-9626-B820-0C2A0CF0670E");
        this.f1811a.startActivity(intent);
    }
}
