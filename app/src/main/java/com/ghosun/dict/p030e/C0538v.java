package com.ghosun.dict.p030e;

import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WordBookGroupActivity;
import com.ghosun.dict.p031f.C0580t;

/* JADX INFO: renamed from: com.ghosun.dict.e.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0538v extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    LinearLayout f2172d;

    /* JADX INFO: renamed from: e */
    TextView f2173e;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordinbooks;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2172d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2173e = (TextView) view.findViewById(R.id.tvContent);
        if (((WordBookGroupActivity) this.f542a.f532a).f1032a.m759c().m1385b()) {
            this.f2173e.setTextColor(-3355444);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        this.f2173e.setText(Html.fromHtml(((C0580t) this.f544c).name));
    }
}
