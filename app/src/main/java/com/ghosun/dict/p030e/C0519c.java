package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.DownLibActivity;
import com.ghosun.dict.p031f.C0583w;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.e.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0519c extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2109d;

    /* JADX INFO: renamed from: e */
    TextView f2110e;

    /* JADX INFO: renamed from: f */
    TextView f2111f;

    /* JADX INFO: renamed from: g */
    ImageView f2112g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2109d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2110e = (TextView) view.findViewById(R.id.TextView1);
        this.f2111f = (TextView) view.findViewById(R.id.TextView2);
        this.f2111f.setTextColor(-7829368);
        this.f2112g = (ImageView) view.findViewById(R.id.ImageView1);
        if (((DownLibActivity) this.f542a.f532a).f678a.m759c().m1385b()) {
            this.f2110e.setTextColor(-3355444);
        } else {
            this.f2110e.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0583w c0583w = (C0583w) this.f544c;
        this.f2110e.setText(c0583w.nd_name);
        if (!C0204e.m666a(c0583w.nd_version)) {
            this.f2110e.append(".版本:");
            this.f2110e.append(c0583w.nd_version);
        }
        if (this.f543b == 0) {
            this.f2111f.setVisibility(8);
            this.f2112g.setVisibility(0);
            return;
        }
        if (this.f543b == 1) {
            this.f2111f.setVisibility(8);
            this.f2112g.setVisibility(4);
        } else if (this.f543b == this.f542a.getCount() - 1) {
            this.f2111f.setVisibility(8);
            this.f2112g.setVisibility(0);
        } else {
            this.f2111f.setVisibility(0);
            this.f2112g.setVisibility(4);
            this.f2111f.setText(c0583w.isInit ? "已加载" : "未加载");
        }
    }
}
