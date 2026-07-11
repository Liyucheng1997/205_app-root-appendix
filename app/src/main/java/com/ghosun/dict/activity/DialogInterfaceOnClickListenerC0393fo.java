package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fo */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0393fo implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1807a;

    DialogInterfaceOnClickListenerC0393fo(WordMeaning wordMeaning) {
        this.f1807a = wordMeaning;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(this.f1807a.f1472h, (Class<?>) DownLibActivity.class);
        this.f1807a.f1467c = true;
        intent.putExtra("lib_name", "D8822D57-9E34-B9E4-C35B-85D05284D810");
        this.f1807a.startActivity(intent);
    }
}
