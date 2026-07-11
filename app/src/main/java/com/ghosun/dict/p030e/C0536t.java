package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.SynonymListActivity;
import com.ghosun.dict.p027d.C0499e;
import com.ghosun.dict.p031f.C0571k;

/* JADX INFO: renamed from: com.ghosun.dict.e.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0536t extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2165d;

    /* JADX INFO: renamed from: e */
    TextView f2166e;

    /* JADX INFO: renamed from: f */
    TextView f2167f;

    /* JADX INFO: renamed from: g */
    ImageView f2168g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2165d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2166e = (TextView) view.findViewById(R.id.TextView1);
        this.f2167f = (TextView) view.findViewById(R.id.TextView2);
        this.f2168g = (ImageView) view.findViewById(R.id.ImageView1);
        this.f2167f.setTextColor(-7829368);
        if (((SynonymListActivity) this.f542a.f532a).f976a.m759c().m1385b()) {
            this.f2166e.setTextColor(-3355444);
        } else {
            this.f2166e.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0571k c0571k = (C0571k) this.f544c;
        SynonymListActivity synonymListActivity = (SynonymListActivity) this.f542a.f532a;
        C0499e c0499eM759c = synonymListActivity.f976a.m759c();
        String str = new String(c0571k.getWord());
        str.toLowerCase();
        if ((c0571k.level & 1022) != 0) {
            this.f2168g.setImageResource(c0499eM759c.f2042e);
            this.f2168g.setVisibility(0);
        } else {
            this.f2168g.setVisibility(4);
        }
        this.f2166e.getPaint().setFakeBoldText(true);
        this.f2166e.setText(str);
        String str2 = new String(synonymListActivity.f976a.m760d().m1302a(c0571k.pos, c0571k.length));
        int iIndexOf = str2.indexOf("<hr>");
        if (iIndexOf > 0) {
            str2 = str2.substring(0, iIndexOf);
        }
        this.f2167f.setText(str2);
    }
}
