package com.ghosun.dict.p030e;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.MainWordDictActivity;
import com.ghosun.dict.p027d.C0499e;
import com.ghosun.dict.p031f.C0571k;

/* JADX INFO: renamed from: com.ghosun.dict.e.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0525i extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2130d;

    /* JADX INFO: renamed from: e */
    TextView f2131e;

    /* JADX INFO: renamed from: f */
    TextView f2132f;

    /* JADX INFO: renamed from: g */
    ImageView f2133g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2130d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2131e = (TextView) view.findViewById(R.id.TextView1);
        this.f2132f = (TextView) view.findViewById(R.id.TextView2);
        this.f2133g = (ImageView) view.findViewById(R.id.ImageView1);
        this.f2132f.setTextColor(-7829368);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        int iLastIndexOf;
        C0571k c0571k = (C0571k) this.f544c;
        MainWordDictActivity mainWordDictActivity = (MainWordDictActivity) this.f542a.f532a;
        C0499e c0499eM759c = mainWordDictActivity.f836b.m759c();
        String str = new String(c0571k.getWord());
        String lowerCase = str.toLowerCase();
        if ((c0571k.level & 1022) != 0) {
            this.f2133g.setImageResource(c0499eM759c.f2042e);
            this.f2133g.setVisibility(0);
        } else {
            this.f2133g.setVisibility(4);
        }
        if (c0499eM759c.m1385b()) {
            this.f2131e.setTextColor(-3355444);
            this.f2131e.setText(str);
        } else {
            this.f2131e.setTextColor(-16777216);
            if (lowerCase.startsWith(mainWordDictActivity.f837c)) {
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new ForegroundColorSpan(Color.rgb(128, 0, 0)), 0, mainWordDictActivity.f837c.length(), 33);
                this.f2131e.setText(spannableString);
            } else {
                this.f2131e.setText(str);
            }
        }
        if (!mainWordDictActivity.f836b.m760d().m1331r() && !this.f542a.m686d(this.f543b)) {
            this.f2132f.setVisibility(8);
            return;
        }
        String str2 = new String(mainWordDictActivity.f840f == 1 ? mainWordDictActivity.f836b.m760d().m1316f(mainWordDictActivity.f836b.m760d().m1308c(c0571k.word)) : mainWordDictActivity.f836b.m760d().m1302a(c0571k.pos, c0571k.length));
        this.f2132f.setText((!str2.endsWith("】") || (iLastIndexOf = str2.lastIndexOf("【")) <= 0) ? str2 : str2.substring(0, iLastIndexOf));
        this.f2132f.setVisibility(0);
    }
}
