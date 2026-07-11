package com.ghosun.dict.activity;

import android.widget.CompoundButton;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ds */
/* JADX INFO: loaded from: classes.dex */
class C0343ds implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardMoreActivity f1741a;

    C0343ds(WordCardMoreActivity wordCardMoreActivity) {
        this.f1741a = wordCardMoreActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.f1741a.f1266o = compoundButton.getId();
            for (int i = 0; i < this.f1741a.f1263l.length; i++) {
                this.f1741a.f1263l[i].setChecked(compoundButton == this.f1741a.f1263l[i]);
            }
        }
    }
}
