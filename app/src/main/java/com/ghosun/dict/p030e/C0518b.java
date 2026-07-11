package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.DerivedListActivity;
import com.ghosun.dict.p031f.C0564d;

/* JADX INFO: renamed from: com.ghosun.dict.e.b */
/* JADX INFO: loaded from: classes.dex */
public class C0518b extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2106d;

    /* JADX INFO: renamed from: e */
    TextView f2107e;

    /* JADX INFO: renamed from: f */
    TextView f2108f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2106d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2107e = (TextView) view.findViewById(R.id.TextView1);
        this.f2108f = (TextView) view.findViewById(R.id.TextView2);
        ((ImageView) view.findViewById(R.id.ImageView1)).setVisibility(0);
        this.f2108f.setTextColor(-7829368);
        if (((DerivedListActivity) this.f542a.f532a).f667a.m759c().m1385b()) {
            this.f2107e.setTextColor(-3355444);
        } else {
            this.f2107e.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        DerivedListActivity derivedListActivity = (DerivedListActivity) this.f542a.f532a;
        C0564d c0564d = (C0564d) this.f544c;
        this.f2107e.setText(new String(c0564d.name));
        int iM1354a = ((MyApplication) derivedListActivity.getApplication()).m761e().m1354a(c0564d.name.toLowerCase());
        if (iM1354a != -1) {
            this.f2107e.setText(new String(((MyApplication) derivedListActivity.getApplication()).m761e().m1368f(iM1354a).getMeaning()));
        }
        this.f2108f.setText(c0564d.author);
        this.f2108f.setVisibility(0);
    }
}
