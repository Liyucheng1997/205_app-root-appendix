package com.ghosun.dict.activity;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dn */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0338dn implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardLineActivity f1735a;

    ViewOnClickListenerC0338dn(WordCardLineActivity wordCardLineActivity) {
        this.f1735a = wordCardLineActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f1735a.f1224B != null) {
            this.f1735a.f1224B.setBackgroundColor(-1);
        }
        this.f1735a.f1224B = (TextView) view;
        this.f1735a.f1224B.setBackgroundResource(this.f1735a.f1226a.m759c().f2041d);
    }
}
