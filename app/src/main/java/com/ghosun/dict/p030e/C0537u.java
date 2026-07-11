package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WebReadListActivity;
import com.ghosun.dict.p031f.C0584x;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.e.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0537u extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2169d;

    /* JADX INFO: renamed from: e */
    TextView f2170e;

    /* JADX INFO: renamed from: f */
    TextView f2171f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2169d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2170e = (TextView) view.findViewById(R.id.TextView1);
        this.f2171f = (TextView) view.findViewById(R.id.TextView2);
        this.f2171f.setTextColor(-7829368);
        ((ImageView) view.findViewById(R.id.ImageView1)).setVisibility(0);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0584x c0584x = (C0584x) this.f544c;
        if (((WebReadListActivity) this.f542a.f532a).f1008a.m759c().m1385b()) {
            this.f2170e.setTextColor(-3355444);
        } else {
            this.f2170e.setTextColor(c0584x.read_type == 0 ? -16777216 : -7829368);
        }
        this.f2170e.setText(c0584x.gn_title);
        this.f2171f.setText(C0204e.m666a(c0584x.gn_update_time) ? ConstantsUI.PREF_FILE_PATH : c0584x.gn_update_time);
    }
}
