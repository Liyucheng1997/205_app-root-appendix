package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.SuggestionListActivity;
import com.ghosun.dict.p031f.C0578r;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.e.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0534r extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2161d;

    /* JADX INFO: renamed from: e */
    TextView f2162e;

    /* JADX INFO: renamed from: f */
    TextView f2163f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2161d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2162e = (TextView) view.findViewById(R.id.TextView1);
        this.f2163f = (TextView) view.findViewById(R.id.TextView2);
        ((ImageView) view.findViewById(R.id.ImageView1)).setVisibility(4);
        if (((SuggestionListActivity) this.f542a.f532a).f965a.m759c().m1385b()) {
            this.f2162e.setTextColor(-3355444);
        } else {
            this.f2162e.setTextColor(-12303292);
        }
        this.f2163f.setTextColor(-7829368);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0578r c0578r = (C0578r) this.f544c;
        this.f2162e.setText(c0578r.fb_title);
        if (C0204e.m666a(c0578r.fb_result)) {
            this.f2163f.setVisibility(8);
            return;
        }
        this.f2163f.setVisibility(0);
        this.f2163f.setText("回复:");
        this.f2163f.append(c0578r.fb_result);
    }
}
