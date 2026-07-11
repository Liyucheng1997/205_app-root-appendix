package com.ghosun.dict.activity;

import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ei */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0360ei implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    Handler f1763a = new HandlerC0361ej(this);

    /* JADX INFO: renamed from: b */
    boolean f1764b = false;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ WordCardSpellWordActivity f1765c;

    ViewOnClickListenerC0360ei(WordCardSpellWordActivity wordCardSpellWordActivity) {
        this.f1765c = wordCardSpellWordActivity;
    }

    @Override // android.view.View.OnClickListener
    public synchronized void onClick(View view) {
        if (!this.f1764b) {
            if (view == this.f1765c.f1399q) {
                CharSequence text = this.f1765c.f1397o.getText();
                if (text.length() > 0) {
                    this.f1765c.f1397o.setText(text.subSequence(0, text.length() - 1));
                }
            } else if (view == this.f1765c.f1400r) {
                this.f1765c.f1397o.setText(ConstantsUI.PREF_FILE_PATH);
            } else {
                String strTrim = ((Button) view).getText().toString().trim();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(this.f1765c.f1397o.getText().toString().trim());
                stringBuffer.append(strTrim);
                String string = stringBuffer.toString();
                if (this.f1765c.f1387e.indexOf(string) != 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strTrim);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), 0, strTrim.length(), 33);
                    this.f1765c.f1397o.append(spannableStringBuilder);
                } else {
                    this.f1765c.f1397o.append(strTrim);
                    if (C0204e.m665a(this.f1765c.f1387e, string)) {
                        this.f1765c.f1377A.m858l(this.f1765c.f1386d.wc_id);
                        this.f1764b = true;
                        this.f1763a.sendEmptyMessageDelayed(0, 3000L);
                        this.f1765c.f1398p.setText((String) this.f1765c.f1398p.getTag());
                        Toast.makeText(this.f1765c.f1389g, "答对啦！", 0).show();
                    }
                }
            }
        }
    }
}
