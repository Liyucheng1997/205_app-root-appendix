package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0562b;

/* JADX INFO: renamed from: com.ghosun.dict.e.aa */
/* JADX INFO: loaded from: classes.dex */
public final class C0507aa extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    LinearLayout f2073d;

    /* JADX INFO: renamed from: e */
    TextView f2074e;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordinbooks;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2073d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2074e = (TextView) view.findViewById(R.id.tvContent);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0562b c0562b = (C0562b) this.f544c;
        if (this.f543b == this.f542a.getCount() - 1) {
            this.f2074e.setText("更多...");
            return;
        }
        this.f2074e.setText(c0562b.wwb_name);
        this.f2074e.append("-第");
        this.f2074e.append(String.valueOf(c0562b.now_lesson + 1));
        this.f2074e.append("课");
    }
}
