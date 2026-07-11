package com.ghosun.dict.p030e;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.NetLibActivity;
import com.ghosun.dict.p031f.C0583w;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.platformtools.Util;

/* JADX INFO: renamed from: com.ghosun.dict.e.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0530n extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2147d;

    /* JADX INFO: renamed from: e */
    TextView f2148e;

    /* JADX INFO: renamed from: f */
    TextView f2149f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2147d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2148e = (TextView) view.findViewById(R.id.TextView1);
        this.f2148e.setSingleLine(true);
        this.f2149f = (TextView) view.findViewById(R.id.TextView2);
        this.f2149f.setTextColor(-7829368);
        if (((NetLibActivity) this.f542a.f532a).f891a.m759c().m1385b()) {
            this.f2148e.setTextColor(-3355444);
        } else {
            this.f2148e.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0583w c0583w = (C0583w) this.f544c;
        this.f2148e.setText(c0583w.nd_name);
        this.f2148e.append(",V");
        this.f2148e.append(c0583w.nd_version);
        this.f2148e.append("[");
        this.f2148e.append(C0204e.m664a(c0583w.nd_size * Util.BYTE_OF_KB));
        this.f2148e.append("]");
        switch (c0583w.state) {
            case 0:
                this.f2149f.setText("未下载");
                break;
            case 1:
                this.f2149f.setText("下载中...");
                break;
            case 2:
                this.f2149f.setText("已下载  点击解压");
                break;
            case 3:
                this.f2149f.setText("解压中...");
                break;
            case 4:
                this.f2149f.setText("已下载");
                break;
            case 5:
                this.f2149f.setText("已下载");
                break;
        }
        this.f2149f.append("  更新日期:");
        if (C0204e.m665a(c0583w.nd_version, c0583w.old_version)) {
            this.f2149f.append(c0583w.update_time);
            return;
        }
        SpannableString spannableString = new SpannableString(c0583w.update_time);
        spannableString.setSpan(new ForegroundColorSpan(-65536), 0, c0583w.update_time.length(), 33);
        this.f2149f.append(spannableString);
    }
}
