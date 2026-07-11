package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WordCardWordListActivity;
import com.ghosun.dict.p031f.C0556am;

/* JADX INFO: renamed from: com.ghosun.dict.e.ac */
/* JADX INFO: loaded from: classes.dex */
public class C0509ac extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2078d;

    /* JADX INFO: renamed from: e */
    TextView f2079e;

    /* JADX INFO: renamed from: f */
    TextView f2080f;

    /* JADX INFO: renamed from: g */
    ImageView f2081g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2078d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2079e = (TextView) view.findViewById(R.id.TextView1);
        this.f2080f = (TextView) view.findViewById(R.id.TextView2);
        this.f2081g = (ImageView) view.findViewById(R.id.ImageView1);
        this.f2080f.setTextColor(-7829368);
        if (((WordCardWordListActivity) this.f542a.f532a).f1433b.m759c().m1385b()) {
            this.f2079e.setTextColor(-3355444);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        int iLastIndexOf;
        C0556am c0556am = (C0556am) this.f544c;
        this.f2081g.setVisibility(8);
        this.f2079e.setText(c0556am.wc_word);
        String strSubstring = c0556am.wc_meaning;
        if (strSubstring.endsWith("】") && (iLastIndexOf = strSubstring.lastIndexOf("【")) > 0) {
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        this.f2080f.setText(strSubstring);
        this.f2080f.setVisibility(0);
    }
}
