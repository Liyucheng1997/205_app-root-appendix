package com.ghosun.dict.activity;

import android.view.View;
import android.widget.TextView;
import com.ghosun.dict.p031f.C0556am;
import com.p013a.C0201b;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.activity.do */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0339do implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardLineActivity f1736a;

    ViewOnClickListenerC0339do(WordCardLineActivity wordCardLineActivity) {
        this.f1736a = wordCardLineActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f1736a.f1224B == null) {
            return;
        }
        view.setBackgroundResource(this.f1736a.f1226a.m759c().f2041d);
        String string = this.f1736a.f1224B.getText().toString();
        String string2 = ((TextView) view).getText().toString();
        String str = (String) this.f1736a.f1242q.get(string);
        C0556am c0556am = (C0556am) this.f1736a.f1224B.getTag();
        if (!C0204e.m665a(string2, str)) {
            view.setBackgroundColor(-1);
            c0556am.today_ecount++;
            c0556am.e_count++;
            c0556am.t_count++;
            long jM660b = new C0201b().m660b();
            c0556am.rem_date = jM660b;
            c0556am.err_date = jM660b;
            c0556am.remember_times = 0;
            c0556am.next_date = (long) (jM660b + 4.32E7d);
            this.f1736a.f1245t.m844b(c0556am);
            return;
        }
        this.f1736a.f1245t.m858l(c0556am.wc_id);
        view.setBackgroundResource(this.f1736a.f1226a.m759c().f2041d);
        this.f1736a.f1224B.setVisibility(4);
        this.f1736a.f1224B.setClickable(false);
        this.f1736a.f1224B = null;
        view.setVisibility(4);
        view.setClickable(false);
        this.f1736a.f1229d--;
        if (this.f1736a.f1229d <= 0) {
            this.f1736a.m1106b();
        }
    }
}
