package com.ghosun.dict.p030e;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.SentenceListActivity;
import com.ghosun.dict.p031f.C0550ag;

/* JADX INFO: renamed from: com.ghosun.dict.e.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0533q extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2157d;

    /* JADX INFO: renamed from: e */
    TextView f2158e;

    /* JADX INFO: renamed from: f */
    TextView f2159f;

    /* JADX INFO: renamed from: g */
    int f2160g = Color.rgb(0, 128, 77);

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2157d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2158e = (TextView) view.findViewById(R.id.TextView1);
        this.f2159f = (TextView) view.findViewById(R.id.TextView2);
        this.f2159f.setTextColor(-7829368);
        if (((SentenceListActivity) this.f542a.f532a).f954a.m759c().m1385b()) {
            this.f2158e.setTextColor(-3355444);
        } else {
            this.f2158e.setTextColor(-16777216);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0550ag c0550ag = (C0550ag) this.f544c;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c0550ag.e_english);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f2160g), c0550ag.e_index, c0550ag.e_index + c0550ag.e_length, 33);
        this.f2158e.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(c0550ag.e_chinese);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(this.f2160g), c0550ag.c_index, c0550ag.c_length + c0550ag.c_index, 33);
        this.f2159f.setText(spannableStringBuilder2);
    }
}
