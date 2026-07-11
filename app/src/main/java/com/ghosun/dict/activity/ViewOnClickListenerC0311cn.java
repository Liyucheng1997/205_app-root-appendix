package com.ghosun.dict.activity;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cn */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0311cn implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExamActivity f1679a;

    ViewOnClickListenerC0311cn(WordCardExamActivity wordCardExamActivity) {
        this.f1679a = wordCardExamActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        synchronized (this) {
            if (this.f1679a.f1127F) {
                return;
            }
            if (this.f1679a.f1133L) {
                this.f1679a.f1133L = false;
                TextView textView = (TextView) view;
                int iIntValue = ((Integer) textView.getTag()).intValue();
                if (this.f1679a.f1132K.answer >= 0) {
                    ((TextView) this.f1679a.f1156w.getChildAt(this.f1679a.f1132K.answer)).setTextColor(-16777216);
                }
                this.f1679a.f1132K.answer = iIntValue;
                textView.setTextColor(-65536);
                ((RadioButton) this.f1679a.f1159z.getChildAt(this.f1679a.f1132K.f0id)).setBackgroundDrawable(this.f1679a.m1052a(R.drawable.wordcardexam_rb_bg4));
                this.f1679a.f1131J.remove(Integer.valueOf(this.f1679a.f1132K.f0id));
                int i = this.f1679a.f1132K.f0id + 1;
                if (i < this.f1679a.f1125D.questions.size() && this.f1679a.f1131J.contains(Integer.valueOf(i))) {
                    this.f1679a.f1142i.sendEmptyMessageDelayed(i, 500L);
                } else if (this.f1679a.f1131J.size() > 0) {
                    this.f1679a.f1142i.sendEmptyMessageDelayed(((Integer) this.f1679a.f1131J.get(0)).intValue(), 500L);
                } else {
                    this.f1679a.m1062b();
                }
            }
        }
    }
}
