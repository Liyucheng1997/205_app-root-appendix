package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WordByTalksActivity;
import com.ghosun.dict.p031f.C0561ar;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.e.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0541y extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2181d;

    /* JADX INFO: renamed from: e */
    TextView f2182e;

    /* JADX INFO: renamed from: f */
    TextView f2183f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2181d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2182e = (TextView) view.findViewById(R.id.TextView1);
        this.f2183f = (TextView) view.findViewById(R.id.TextView2);
        this.f2183f.setTextColor(-7829368);
        ((ImageView) view.findViewById(R.id.ImageView1)).setVisibility(0);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0561ar c0561ar = (C0561ar) this.f544c;
        if (((WordByTalksActivity) this.f542a.f532a).f1071a.m759c().m1385b()) {
            this.f2182e.setTextColor(-3355444);
        } else {
            this.f2182e.setTextColor(c0561ar.read_type == 0 ? -16777216 : -7829368);
        }
        this.f2182e.setText(c0561ar.a_title);
        this.f2183f.setText(C0204e.m666a(c0561ar.a_date) ? ConstantsUI.PREF_FILE_PATH : c0561ar.a_date);
    }
}
