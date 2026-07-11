package com.ghosun.dict.p030e;

import android.graphics.Color;
import android.text.Html;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.MainEtymaDictActivity;
import com.ghosun.dict.p031f.C0575o;

/* JADX INFO: renamed from: com.ghosun.dict.e.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0523g extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2123d;

    /* JADX INFO: renamed from: e */
    TextView f2124e;

    /* JADX INFO: renamed from: f */
    TextView f2125f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2123d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2124e = (TextView) view.findViewById(R.id.TextView1);
        this.f2124e.setSingleLine(true);
        this.f2125f = (TextView) view.findViewById(R.id.TextView2);
        this.f2125f.setTextColor(-7829368);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0575o c0575o = (C0575o) this.f544c;
        MainEtymaDictActivity mainEtymaDictActivity = (MainEtymaDictActivity) this.f542a.f532a;
        String str = new String(c0575o.getWord());
        String lowerCase = str.toLowerCase();
        if (mainEtymaDictActivity.f773b.m759c().m1385b()) {
            this.f2124e.setTextColor(-3355444);
            this.f2124e.setText(str);
        } else {
            this.f2124e.setTextColor(-16777216);
            this.f2124e.getPaint();
            if (lowerCase.startsWith(mainEtymaDictActivity.f775d)) {
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(Color.rgb(128, 0, 0)), 0, mainEtymaDictActivity.f775d.length(), 33);
                this.f2124e.setText(spannableString);
            } else {
                this.f2124e.setText(str);
            }
        }
        if (!mainEtymaDictActivity.f773b.m761e().m1369f() && !this.f542a.m686d(this.f543b)) {
            this.f2125f.setVisibility(8);
            return;
        }
        String str2 = new String(c0575o.getMeaning());
        this.f2125f.setText(str2);
        this.f2125f.setText(Html.fromHtml(str2));
        this.f2125f.setVisibility(0);
    }
}
