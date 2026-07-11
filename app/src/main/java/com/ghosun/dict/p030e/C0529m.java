package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.NetBookLibActivity;
import com.ghosun.dict.p031f.C0582v;

/* JADX INFO: renamed from: com.ghosun.dict.e.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0529m extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2144d;

    /* JADX INFO: renamed from: e */
    TextView f2145e;

    /* JADX INFO: renamed from: f */
    TextView f2146f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2144d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2145e = (TextView) view.findViewById(R.id.TextView1);
        this.f2146f = (TextView) view.findViewById(R.id.TextView2);
        ((ImageView) view.findViewById(R.id.ImageView1)).setVisibility(0);
        this.f2145e.setTextColor(-7829368);
        if (((NetBookLibActivity) this.f542a.f532a).f866a.m759c().m1385b()) {
            this.f2146f.setTextColor(-3355444);
        } else {
            this.f2146f.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0582v c0582v = (C0582v) this.f544c;
        this.f2145e.setText(new String(c0582v.b_chname));
        this.f2146f.setText(c0582v.auth_chname);
    }
}
