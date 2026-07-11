package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WordBookOperationActivity;
import com.ghosun.dict.p027d.C0499e;
import com.ghosun.dict.p031f.C0559ap;

/* JADX INFO: renamed from: com.ghosun.dict.e.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0539w extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    LinearLayout f2174d;

    /* JADX INFO: renamed from: e */
    TextView f2175e;

    /* JADX INFO: renamed from: f */
    TextView f2176f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordbookoperation;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2174d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2175e = (TextView) view.findViewById(R.id.TextView01);
        this.f2176f = (TextView) view.findViewById(R.id.TextView02);
        C0499e c0499eM759c = ((WordBookOperationActivity) this.f542a.f532a).f1044a.m759c();
        this.f2176f.setTextColor(-7829368);
        if (c0499eM759c.m1385b()) {
            this.f2175e.setTextColor(-3355444);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0559ap c0559ap = (C0559ap) this.f544c;
        this.f2175e.setText(c0559ap.word);
        this.f2176f.setText(c0559ap.meaning);
    }
}
