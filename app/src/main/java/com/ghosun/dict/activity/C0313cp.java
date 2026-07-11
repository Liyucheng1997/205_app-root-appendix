package com.ghosun.dict.activity;

import android.widget.RadioButton;
import android.widget.RadioGroup;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cp */
/* JADX INFO: loaded from: classes.dex */
class C0313cp implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExamActivity f1681a;

    C0313cp(WordCardExamActivity wordCardExamActivity) {
        this.f1681a = wordCardExamActivity;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        int width;
        RadioButton radioButton = (RadioButton) this.f1681a.f1159z.findViewById(i);
        int left = radioButton.getLeft() + (radioButton.getWidth() / 2);
        try {
            width = this.f1681a.f1158y.getWidth() >> 1;
        } catch (Exception e) {
            width = 0;
        }
        if (width <= 0) {
            return;
        }
        this.f1681a.f1158y.smoothScrollBy((left - this.f1681a.f1158y.getScrollX()) - width, 0);
    }
}
