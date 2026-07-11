package com.ghosun.dict.activity;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0547ad;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ce */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0302ce implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExam1Activity f1669a;

    ViewOnClickListenerC0302ce(WordCardExam1Activity wordCardExam1Activity) {
        this.f1669a = wordCardExam1Activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        synchronized (this) {
            if (this.f1669a.f1088F) {
                return;
            }
            if (this.f1669a.f1094L) {
                this.f1669a.f1094L = false;
                TextView textView = (TextView) view;
                int iIntValue = ((Integer) textView.getTag()).intValue();
                int size = this.f1669a.f1086D.questions.size();
                for (int i = 0; i < size; i++) {
                    C0547ad c0547ad = (C0547ad) this.f1669a.f1086D.questions.get(i);
                    if (c0547ad.answer == iIntValue) {
                        c0547ad.answer = -1;
                        ((RadioButton) this.f1669a.f1121z.getChildAt(c0547ad.f0id)).setBackgroundDrawable(this.f1669a.m1014a(R.drawable.wordcardexam_rb_bg));
                        this.f1669a.f1092J.add(Integer.valueOf(c0547ad.f0id));
                        break;
                    }
                }
                if (this.f1669a.f1093K.answer >= 0) {
                    TextView textView2 = (TextView) this.f1669a.f1118w.getChildAt(this.f1669a.f1093K.answer);
                    textView2.setTextColor(-16777216);
                    textView2.getPaint().setUnderlineText(false);
                }
                this.f1669a.f1093K.answer = iIntValue;
                textView.setTextColor(this.f1669a.getResources().getColor(this.f1669a.f1095M[this.f1669a.f1093K.f0id]));
                textView.getPaint().setUnderlineText(true);
                ((RadioButton) this.f1669a.f1121z.getChildAt(this.f1669a.f1093K.f0id)).setBackgroundDrawable(this.f1669a.m1031c(this.f1669a.f1095M[this.f1669a.f1093K.f0id]));
                this.f1669a.f1092J.remove(Integer.valueOf(this.f1669a.f1093K.f0id));
                int i2 = this.f1669a.f1093K.f0id + 1;
                if (i2 < this.f1669a.f1086D.questions.size() && this.f1669a.f1092J.contains(Integer.valueOf(i2))) {
                    this.f1669a.f1104i.sendEmptyMessageDelayed(i2, 500L);
                } else if (this.f1669a.f1092J.size() > 0) {
                    this.f1669a.f1104i.sendEmptyMessageDelayed(((Integer) this.f1669a.f1092J.get(0)).intValue(), 500L);
                } else {
                    this.f1669a.m1028b();
                }
            }
        }
    }
}
