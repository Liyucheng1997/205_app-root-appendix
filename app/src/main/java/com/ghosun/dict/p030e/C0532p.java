package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.ScoreListActivity;
import com.ghosun.dict.p031f.C0546ac;

/* JADX INFO: renamed from: com.ghosun.dict.e.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0532p extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2154d;

    /* JADX INFO: renamed from: e */
    TextView f2155e;

    /* JADX INFO: renamed from: f */
    TextView f2156f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2154d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2155e = (TextView) view.findViewById(R.id.TextView1);
        this.f2156f = (TextView) view.findViewById(R.id.TextView2);
        this.f2156f.setVisibility(0);
        this.f2156f.setTextColor(-7829368);
        ((ImageView) view.findViewById(R.id.ImageView1)).setVisibility(4);
        if (((ScoreListActivity) this.f542a.f532a).f943a.m759c().m1385b()) {
            this.f2156f.setTextColor(-3355444);
        } else {
            this.f2156f.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0546ac c0546ac = (C0546ac) this.f544c;
        this.f2155e.setText(String.valueOf(this.f543b + 1));
        this.f2155e.append("-[");
        this.f2155e.append(c0546ac.update_time);
        this.f2155e.append("]-积分:");
        this.f2155e.append(String.valueOf(c0546ac.u_prize));
        this.f2156f.setText(c0546ac.pd_title);
    }
}
