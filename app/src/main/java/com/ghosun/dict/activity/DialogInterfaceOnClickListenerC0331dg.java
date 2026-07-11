package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p031f.C0555al;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dg */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0331dg implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardLibChooseActivity f1714a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0555al f1715b;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ int f1716c;

    DialogInterfaceOnClickListenerC0331dg(WordCardLibChooseActivity wordCardLibChooseActivity, C0555al c0555al, int i) {
        this.f1714a = wordCardLibChooseActivity;
        this.f1715b = c0555al;
        this.f1716c = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        new AsyncTaskC0332dh(this.f1714a, this.f1715b).execute(Integer.valueOf(this.f1716c));
    }
}
