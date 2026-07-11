package com.ghosun.dict.activity;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import com.ghosun.dict.R;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ee */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0356ee implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    boolean f1757a = false;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ WordCardSpellSentenceActivity f1758b;

    ViewOnClickListenerC0356ee(WordCardSpellSentenceActivity wordCardSpellSentenceActivity) {
        this.f1758b = wordCardSpellSentenceActivity;
    }

    @Override // android.view.View.OnClickListener
    public synchronized void onClick(View view) {
        int length;
        if (this.f1758b.f1369s == view) {
            this.f1758b.m1139a(this.f1758b.f1353c + 1);
            this.f1757a = false;
        } else if (!this.f1757a) {
            if (this.f1758b.f1367q == view) {
                String str = (String) this.f1758b.f1350H.get(Integer.valueOf(this.f1758b.f1344B.size()));
                if (str != null) {
                    this.f1758b.f1344B.add(str);
                    this.f1758b.f1364n.append(" ");
                    if (C0204e.m665a(this.f1758b.f1354d, str)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-16711936), 0, str.length(), 33);
                        this.f1758b.f1364n.append(spannableStringBuilder);
                    } else {
                        this.f1758b.f1364n.append(str);
                    }
                    if (this.f1758b.f1345C.size() <= 0 && this.f1758b.f1350H.size() == this.f1758b.f1344B.size()) {
                        this.f1757a = true;
                        this.f1758b.f1364n.setText(this.f1758b.f1355e);
                        Toast.makeText(this.f1758b.f1357g, "请记住哦！", 0).show();
                    }
                }
            } else if (this.f1758b.f1368r == view) {
                int size = this.f1758b.f1344B.size() - 1;
                if (size >= 0) {
                    String str2 = (String) this.f1758b.f1344B.remove(size);
                    this.f1758b.f1345C.remove(Integer.valueOf(size));
                    if (str2 != null) {
                        CharSequence text = this.f1758b.f1364n.getText();
                        if (text.length() > 0 && (length = (text.length() - 1) - str2.length()) >= 0) {
                            this.f1758b.f1364n.setText(text.subSequence(0, length));
                        }
                    }
                }
            } else {
                Button button = (Button) view;
                String strTrim = button.getText().toString().trim();
                String str3 = (String) this.f1758b.f1350H.get(Integer.valueOf(this.f1758b.f1344B.size()));
                this.f1758b.f1344B.add(strTrim);
                if (C0204e.m665a(strTrim, str3)) {
                    button.setBackgroundResource(R.drawable.setting_ibtn_bg_selector_4);
                    this.f1758b.f1364n.append(" ");
                    if (C0204e.m665a(this.f1758b.f1354d, strTrim)) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strTrim);
                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(-16711936), 0, strTrim.length(), 33);
                        this.f1758b.f1364n.append(spannableStringBuilder2);
                    } else {
                        this.f1758b.f1364n.append(strTrim);
                    }
                    if (this.f1758b.f1345C.size() <= 0 && this.f1758b.f1350H.size() == this.f1758b.f1344B.size()) {
                        this.f1757a = true;
                        this.f1758b.f1364n.setText(this.f1758b.f1355e);
                        Toast.makeText(this.f1758b.f1357g, "答对啦！", 0).show();
                    }
                } else {
                    this.f1758b.f1345C.add(Integer.valueOf(this.f1758b.f1344B.size() - 1));
                    this.f1758b.f1364n.append(" ");
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(strTrim);
                    spannableStringBuilder3.setSpan(new ForegroundColorSpan(-65536), 0, strTrim.length(), 33);
                    this.f1758b.f1364n.append(spannableStringBuilder3);
                }
            }
        }
    }
}
