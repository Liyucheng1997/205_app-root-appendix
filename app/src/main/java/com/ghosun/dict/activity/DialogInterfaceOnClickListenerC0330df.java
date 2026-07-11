package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p031f.C0555al;

/* JADX INFO: renamed from: com.ghosun.dict.activity.df */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0330df implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardLibChooseActivity f1712a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0555al f1713b;

    DialogInterfaceOnClickListenerC0330df(WordCardLibChooseActivity wordCardLibChooseActivity, C0555al c0555al) {
        this.f1712a = wordCardLibChooseActivity;
        this.f1713b = c0555al;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        new AsyncTaskC0334dj(this.f1712a, this.f1713b).execute(0);
    }
}
