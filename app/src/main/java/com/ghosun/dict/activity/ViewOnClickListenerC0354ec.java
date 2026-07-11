package com.ghosun.dict.activity;

import android.view.View;
import com.p013a.C0201b;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ec */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0354ec implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardSelectActivity f1755a;

    ViewOnClickListenerC0354ec(WordCardSelectActivity wordCardSelectActivity) {
        this.f1755a = wordCardSelectActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (((Boolean) view.getTag()).booleanValue()) {
            this.f1755a.f1339w.m858l(this.f1755a.f1320d.wc_id);
            this.f1755a.m1133a(this.f1755a.f1319c + 1);
            return;
        }
        this.f1755a.f1320d.today_ecount++;
        this.f1755a.f1320d.e_count++;
        this.f1755a.f1320d.t_count++;
        long jM660b = new C0201b().m660b();
        this.f1755a.f1320d.rem_date = jM660b;
        this.f1755a.f1320d.err_date = jM660b;
        this.f1755a.f1320d.remember_times = 0;
        this.f1755a.f1320d.next_date = (long) (jM660b + 4.32E7d);
        this.f1755a.f1339w.m844b(this.f1755a.f1320d);
        this.f1755a.m1133a(this.f1755a.f1319c);
    }
}
