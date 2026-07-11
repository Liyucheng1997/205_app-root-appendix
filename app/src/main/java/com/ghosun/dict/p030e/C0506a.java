package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.BookLibActivity;
import com.ghosun.dict.p031f.C0564d;

/* JADX INFO: renamed from: com.ghosun.dict.e.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0506a extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2070d;

    /* JADX INFO: renamed from: e */
    TextView f2071e;

    /* JADX INFO: renamed from: f */
    TextView f2072f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2070d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2071e = (TextView) view.findViewById(R.id.TextView1);
        this.f2072f = (TextView) view.findViewById(R.id.TextView2);
        ((ImageView) view.findViewById(R.id.ImageView1)).setVisibility(0);
        this.f2072f.setTextColor(-7829368);
        if (((BookLibActivity) this.f542a.f532a).f646a.m759c().m1385b()) {
            this.f2071e.setTextColor(-3355444);
        } else {
            this.f2071e.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        if (this.f543b == this.f542a.getCount() - 1) {
            this.f2071e.setText("下载更多精品图书");
            this.f2072f.setVisibility(8);
        } else {
            C0564d c0564d = (C0564d) this.f544c;
            this.f2071e.setText(new String(c0564d.name));
            this.f2072f.setText(c0564d.author);
            this.f2072f.setVisibility(0);
        }
    }
}
