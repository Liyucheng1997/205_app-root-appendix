package com.ghosun.dict.activity;

import android.widget.RadioButton;
import android.widget.RadioGroup;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cg */
/* JADX INFO: loaded from: classes.dex */
class C0304cg implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExam1Activity f1671a;

    C0304cg(WordCardExam1Activity wordCardExam1Activity) {
        this.f1671a = wordCardExam1Activity;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        int width;
        RadioButton radioButton = (RadioButton) this.f1671a.f1121z.findViewById(i);
        int left = radioButton.getLeft() + (radioButton.getWidth() / 2);
        try {
            width = this.f1671a.f1120y.getWidth() >> 1;
        } catch (Exception e) {
            width = 0;
        }
        if (width <= 0) {
            return;
        }
        this.f1671a.f1120y.smoothScrollBy((left - this.f1671a.f1120y.getScrollX()) - width, 0);
    }
}
