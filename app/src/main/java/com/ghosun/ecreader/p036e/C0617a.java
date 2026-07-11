package com.ghosun.ecreader.p036e;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0566f;
import com.ghosun.ecreader.activity.ContentsActivity;
import com.ghosun.ecreader.p035d.C0616d;

/* JADX INFO: renamed from: com.ghosun.ecreader.e.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0617a extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    LinearLayout f2482d;

    /* JADX INFO: renamed from: e */
    TextView f2483e;

    /* JADX INFO: renamed from: f */
    TextView f2484f;

    /* JADX INFO: renamed from: g */
    TextView f2485g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_chapterinfo;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2482d = (LinearLayout) view.findViewById(R.id.LinearLayout);
        this.f2483e = (TextView) view.findViewById(R.id.TextViewNum);
        this.f2484f = (TextView) view.findViewById(R.id.TextViewInfoe);
        this.f2485g = (TextView) view.findViewById(R.id.TextViewInfoc);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0566f c0566f = (C0566f) this.f544c;
        ContentsActivity contentsActivity = (ContentsActivity) this.f542a.f532a;
        this.f2482d.setBackgroundResource(contentsActivity.f2302a.m759c().m1380a());
        this.f2483e.setTextColor(!contentsActivity.f2302a.m759c().m1385b() ? C0616d.f2477b : C0616d.f2476a);
        this.f2484f.setTextColor(!contentsActivity.f2302a.m759c().m1385b() ? C0616d.f2477b : C0616d.f2476a);
        this.f2485g.setTextColor(!contentsActivity.f2302a.m759c().m1385b() ? C0616d.f2477b : C0616d.f2476a);
        this.f2483e.setText(new StringBuilder(String.valueOf(c0566f.chapterNum + 1)).toString());
        this.f2484f.setText(c0566f.eTitle);
        this.f2485g.setText(c0566f.cTitle);
    }
}
