package com.ghosun.dict.activity;

import android.widget.CompoundButton;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dr */
/* JADX INFO: loaded from: classes.dex */
class C0342dr implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardMoreActivity f1740a;

    C0342dr(WordCardMoreActivity wordCardMoreActivity) {
        this.f1740a = wordCardMoreActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.f1740a.f1265n = compoundButton.getId();
            for (int i = 0; i < this.f1740a.f1261j.length; i++) {
                this.f1740a.f1261j[i].setChecked(compoundButton == this.f1740a.f1261j[i]);
            }
        }
    }
}
