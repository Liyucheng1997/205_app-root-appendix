package com.ghosun.dict.p030e;

import android.text.Html;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.EtymaWordsActivity;
import com.ghosun.dict.p031f.C0576p;

/* JADX INFO: renamed from: com.ghosun.dict.e.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0522f extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2120d;

    /* JADX INFO: renamed from: e */
    TextView f2121e;

    /* JADX INFO: renamed from: f */
    TextView f2122f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2120d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2121e = (TextView) view.findViewById(R.id.TextView1);
        this.f2122f = (TextView) view.findViewById(R.id.TextView2);
        this.f2122f.setTextColor(-7829368);
        if (((EtymaWordsActivity) this.f542a.f532a).f718a.m759c().m1385b()) {
            this.f2121e.setTextColor(-3355444);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        EtymaWordsActivity etymaWordsActivity = (EtymaWordsActivity) this.f542a.f532a;
        if (this.f543b == 0) {
            this.f2121e.setText(new String(etymaWordsActivity.f719b.getWord()));
            this.f2122f.setText(Html.fromHtml(new String(etymaWordsActivity.f719b.getMeaning())));
            this.f2122f.setVisibility(0);
            return;
        }
        C0576p c0576p = (C0576p) this.f544c;
        String str = new String(c0576p.getWord());
        byte[] meaning = c0576p.getMeaning();
        if (meaning == null || meaning.length <= 0) {
            this.f2121e.setText(str);
        } else {
            this.f2121e.setText(new String(c0576p.getMeaning()));
        }
        if (!this.f542a.m686d(this.f543b)) {
            this.f2122f.setVisibility(8);
            return;
        }
        int iM1308c = etymaWordsActivity.f718a.m760d().m1308c(c0576p.getWord());
        if (iM1308c != -1) {
            this.f2122f.setText(Html.fromHtml(new String(etymaWordsActivity.f718a.m760d().m1301a(iM1308c))));
            this.f2122f.setVisibility(0);
        }
    }
}
