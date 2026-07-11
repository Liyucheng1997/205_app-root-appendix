package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.MainWordBookActivity;
import com.ghosun.dict.p027d.C0503i;
import com.ghosun.dict.p031f.C0559ap;

/* JADX INFO: renamed from: com.ghosun.dict.e.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0524h extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    LinearLayout f2126d;

    /* JADX INFO: renamed from: e */
    CheckBox f2127e;

    /* JADX INFO: renamed from: f */
    TextView f2128f;

    /* JADX INFO: renamed from: g */
    TextView f2129g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_mainwordbook;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2126d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2127e = (CheckBox) view.findViewById(R.id.CheckBox01);
        this.f2128f = (TextView) view.findViewById(R.id.TextView01);
        this.f2129g = (TextView) view.findViewById(R.id.TextView02);
        this.f2129g.setTextColor(-7829368);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        MainWordBookActivity mainWordBookActivity = (MainWordBookActivity) this.f542a.f532a;
        if (mainWordBookActivity.f799b.m759c().m1385b()) {
            this.f2128f.setTextColor(-3355444);
        } else {
            this.f2128f.setTextColor(-16777216);
        }
        C0559ap c0559ap = (C0559ap) this.f544c;
        this.f2128f.setText(String.valueOf(this.f543b + 1) + "-" + c0559ap.word);
        if (this.f542a.f536e != 0) {
            if (2 == this.f542a.f536e) {
                this.f2129g.setVisibility(8);
                this.f2127e.setChecked(this.f542a.m686d(this.f543b));
                this.f2127e.setVisibility(0);
                return;
            }
            return;
        }
        this.f2127e.setVisibility(8);
        if (!C0503i.f2063d && mainWordBookActivity.f800c != this.f543b) {
            this.f2129g.setVisibility(8);
        } else {
            this.f2129g.setText(c0559ap.meaning);
            this.f2129g.setVisibility(0);
        }
    }
}
