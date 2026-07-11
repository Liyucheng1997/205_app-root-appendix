package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WordByTalkTypesActivity;
import com.ghosun.dict.p031f.C0560aq;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.e.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0540x extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2177d;

    /* JADX INFO: renamed from: e */
    TextView f2178e;

    /* JADX INFO: renamed from: f */
    TextView f2179f;

    /* JADX INFO: renamed from: g */
    ImageView f2180g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2177d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2178e = (TextView) view.findViewById(R.id.TextView1);
        this.f2179f = (TextView) view.findViewById(R.id.TextView2);
        this.f2179f.setTextColor(-7829368);
        this.f2180g = (ImageView) view.findViewById(R.id.ImageView1);
        if (((WordByTalkTypesActivity) this.f542a.f532a).f1060a.m759c().m1385b()) {
            this.f2178e.setTextColor(-3355444);
        } else {
            this.f2178e.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0560aq c0560aq = (C0560aq) this.f544c;
        this.f2178e.setText(c0560aq.ac_title);
        this.f2179f.setVisibility(C0204e.m666a(c0560aq.ac_desc) ? 8 : 0);
        this.f2179f.setText(c0560aq.ac_desc);
        this.f2180g.setVisibility(this.f542a.m686d(c0560aq.ac_id) ? 0 : 8);
    }
}
