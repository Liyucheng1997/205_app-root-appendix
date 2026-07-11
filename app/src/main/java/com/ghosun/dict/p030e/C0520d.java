package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.DownVoiceActivity;
import com.ghosun.dict.p031f.C0572l;

/* JADX INFO: renamed from: com.ghosun.dict.e.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0520d extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2113d;

    /* JADX INFO: renamed from: e */
    TextView f2114e;

    /* JADX INFO: renamed from: f */
    TextView f2115f;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2113d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2114e = (TextView) view.findViewById(R.id.TextView1);
        this.f2115f = (TextView) view.findViewById(R.id.TextView2);
        this.f2115f.setTextColor(-7829368);
        if (((DownVoiceActivity) this.f542a.f532a).f688a.m759c().m1385b()) {
            this.f2114e.setTextColor(-3355444);
        } else {
            this.f2114e.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0572l c0572l = (C0572l) this.f544c;
        MyApplication myApplication = ((DownVoiceActivity) this.f542a.f532a).f688a;
        c0572l.freshState(MyApplication.f546b);
        this.f2114e.setText("离线语音包" + c0572l.num + "(3.1M)");
        switch (c0572l.state) {
            case 0:
                this.f2115f.setText("未下载");
                break;
            case 1:
                this.f2115f.setText("下载中...");
                break;
            case 2:
                this.f2115f.setText("已下载  点击解压");
                break;
            case 3:
                this.f2115f.setText("解压中...");
                break;
            case 4:
                this.f2115f.setText("完成");
                break;
            case 5:
                this.f2115f.setText("完成");
                break;
        }
    }
}
