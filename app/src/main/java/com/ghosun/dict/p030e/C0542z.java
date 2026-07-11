package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0544aa;

/* JADX INFO: renamed from: com.ghosun.dict.e.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0542z extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2184d;

    /* JADX INFO: renamed from: e */
    TextView f2185e;

    /* JADX INFO: renamed from: f */
    TextView f2186f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2184d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2185e = (TextView) view.findViewById(R.id.TextView1);
        this.f2185e.setSingleLine(true);
        this.f2186f = (TextView) view.findViewById(R.id.TextView2);
        this.f2186f.setTextColor(-7829368);
        this.f2186f.setSingleLine(true);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0544aa c0544aa = (C0544aa) this.f544c;
        this.f2185e.setText(c0544aa.passage_title);
        this.f2186f.setText("错误数:");
        this.f2186f.append(String.valueOf(c0544aa.er_result_flag));
        this.f2186f.append(",完成日期:");
        this.f2186f.append(c0544aa.over_time);
    }
}
