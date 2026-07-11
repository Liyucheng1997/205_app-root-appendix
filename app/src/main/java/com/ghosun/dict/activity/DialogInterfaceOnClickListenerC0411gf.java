package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gf */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0411gf implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1828a;

    DialogInterfaceOnClickListenerC0411gf(WordMeaning wordMeaning) {
        this.f1828a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1828a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1828a.f1467c = true;
        intent.putExtra("lib_name", "8EAAA88D-96E6-E0B2-78ED-FEC134270C42");
        this.f1828a.startActivity(intent);
    }
}
