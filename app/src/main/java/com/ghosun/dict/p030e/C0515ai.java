package com.ghosun.dict.p030e;

import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0548ae;
import com.p013a.C0204e;

/* JADX INFO: renamed from: com.ghosun.dict.e.ai */
/* JADX INFO: loaded from: classes.dex */
public final class C0515ai extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    LinearLayout f2098d;

    /* JADX INFO: renamed from: e */
    TextView f2099e;

    /* JADX INFO: renamed from: f */
    TextView f2100f;

    /* JADX INFO: renamed from: g */
    ImageView f2101g;

    /* JADX INFO: renamed from: h */
    ImageView f2102h;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordremember;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2098d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2099e = (TextView) view.findViewById(R.id.tvDate);
        this.f2100f = (TextView) view.findViewById(R.id.tvContent);
        this.f2101g = (ImageView) view.findViewById(R.id.ivContent);
        this.f2102h = (ImageView) view.findViewById(R.id.IVMore);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0548ae c0548ae = (C0548ae) this.f544c;
        this.f2099e.setText(c0548ae.update_date);
        if (c0548ae.link_id == null || c0548ae.link_id.length() <= 0) {
            this.f2102h.setVisibility(8);
        } else {
            this.f2102h.setVisibility(0);
        }
        if (c0548ae.word_type != 3) {
            this.f2100f.setText(Html.fromHtml(C0204e.m669c(c0548ae.word_meaning)));
            this.f2101g.setVisibility(8);
            this.f2100f.setVisibility(0);
        } else {
            String strReplaceAll = c0548ae.word_meaning.replaceAll(" ", "%20");
            String str = String.valueOf(strReplaceAll) + this.f543b;
            this.f2101g.setTag(str);
            new AsyncTaskC0516aj(this, this.f542a.f532a, strReplaceAll, 0, 0, 0, str).m740a();
            this.f2100f.setVisibility(8);
            this.f2101g.setVisibility(0);
        }
    }
}
