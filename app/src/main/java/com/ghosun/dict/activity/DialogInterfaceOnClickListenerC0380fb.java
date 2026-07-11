package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fb */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0380fb implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1794a;

    DialogInterfaceOnClickListenerC0380fb(WordMeaning wordMeaning) {
        this.f1794a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1794a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1794a.f1467c = true;
        intent.putExtra("lib_name", "7AD8677D-4631-FCA3-35F1-84DCFFA1C504");
        this.f1794a.startActivity(intent);
    }
}
