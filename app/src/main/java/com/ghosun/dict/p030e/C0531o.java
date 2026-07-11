package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.NoticesActivity;
import com.ghosun.dict.p031f.C0585y;
import com.p013a.C0201b;

/* JADX INFO: renamed from: com.ghosun.dict.e.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0531o extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2150d;

    /* JADX INFO: renamed from: e */
    TextView f2151e;

    /* JADX INFO: renamed from: f */
    TextView f2152f;

    /* JADX INFO: renamed from: g */
    ImageView f2153g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2150d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2151e = (TextView) view.findViewById(R.id.TextView1);
        this.f2151e.setTextSize(16.0f);
        this.f2152f = (TextView) view.findViewById(R.id.TextView2);
        this.f2153g = (ImageView) view.findViewById(R.id.ImageView1);
        if (((NoticesActivity) this.f542a.f532a).f901a.m759c().m1385b()) {
            this.f2151e.setTextColor(-3355444);
        } else {
            this.f2151e.setTextColor(-12303292);
        }
        this.f2152f.setTextColor(-7829368);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0585y c0585y = (C0585y) this.f544c;
        this.f2151e.setText(c0585y.nt_title);
        this.f2152f.setText(new C0201b(c0585y.update_date).m658a("yyyy-MM-dd HH:mm"));
        if (c0585y.nt_type == 4) {
            this.f2152f.setVisibility(8);
            this.f2153g.setVisibility(0);
        } else {
            this.f2152f.setVisibility(0);
            this.f2153g.setVisibility(8);
        }
    }
}
