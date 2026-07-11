package com.ghosun.dict.activity;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: renamed from: com.ghosun.dict.activity.gk */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0416gk implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordNoteActivity f1833a;

    DialogInterfaceOnClickListenerC0416gk(WordNoteActivity wordNoteActivity) {
        this.f1833a = wordNoteActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1833a.startActivity(new Intent(this.f1833a.f1505n, (Class<?>) LoginActivity.class));
    }
}
