package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.l */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0431l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ EtymonyTreeActivity f1852a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ int f1853b;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ int f1854c;

    DialogInterfaceOnClickListenerC0431l(EtymonyTreeActivity etymonyTreeActivity, int i, int i2) {
        this.f1852a = etymonyTreeActivity;
        this.f1853b = i;
        this.f1854c = i2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (this.f1853b != 4) {
            Intent intent = new Intent(this.f1852a.f732b, (Class<?>) EtymaWordsActivity.class);
            intent.putExtra("etymaId", this.f1854c - 1);
            this.f1852a.startActivity(intent);
        } else {
            Intent intent2 = new Intent(this.f1852a.f732b, (Class<?>) WordMeaning.class);
            intent2.putExtra("wordId", this.f1854c);
            intent2.putExtra("insertIntoDao", true);
            intent2.putExtra("meaningType", 5);
            this.f1852a.startActivity(intent2);
        }
    }
}
