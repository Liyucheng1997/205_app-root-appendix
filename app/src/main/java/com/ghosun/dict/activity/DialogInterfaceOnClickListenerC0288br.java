package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.br */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0288br implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UpSuggestionActivity f1652a;

    DialogInterfaceOnClickListenerC0288br(UpSuggestionActivity upSuggestionActivity) {
        this.f1652a = upSuggestionActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1652a.startActivity(new Intent(this.f1652a.f989b, (Class<?>) LoginActivity.class));
    }
}
