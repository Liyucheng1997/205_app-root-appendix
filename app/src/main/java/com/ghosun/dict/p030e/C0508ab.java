package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WordCardLibChooseActivity;
import com.ghosun.dict.p031f.C0555al;

/* JADX INFO: renamed from: com.ghosun.dict.e.ab */
/* JADX INFO: loaded from: classes.dex */
public final class C0508ab extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    LinearLayout f2075d;

    /* JADX INFO: renamed from: e */
    TextView f2076e;

    /* JADX INFO: renamed from: f */
    ImageView f2077f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordcardlibchoose;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2075d = (LinearLayout) view.findViewById(R.id.item_bg);
        this.f2076e = (TextView) view.findViewById(R.id.TextViewdv1);
        this.f2077f = (ImageView) view.findViewById(R.id.ImageView1);
        if (((WordCardLibChooseActivity) this.f542a.f532a).f1205a.m759c().m1385b()) {
            this.f2076e.setTextColor(-3355444);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0555al c0555al = (C0555al) this.f544c;
        if (c0555al.type == 0) {
            this.f2076e.setText("词库:");
            this.f2076e.append(c0555al.title);
            this.f2076e.append("(");
            this.f2076e.append(String.valueOf(c0555al.count));
            this.f2076e.append(")");
        } else {
            this.f2076e.setText(c0555al.title);
        }
        this.f2077f.setVisibility(this.f542a.m686d(this.f543b) ? 0 : 4);
    }
}
