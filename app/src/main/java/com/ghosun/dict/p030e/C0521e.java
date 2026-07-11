package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.EtymaFreqActivity;
import com.ghosun.dict.p031f.C0575o;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.e.e */
/* JADX INFO: loaded from: classes.dex */
public class C0521e extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    RelativeLayout f2116d;

    /* JADX INFO: renamed from: e */
    TextView f2117e;

    /* JADX INFO: renamed from: f */
    TextView f2118f;

    /* JADX INFO: renamed from: g */
    ImageView f2119g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_vertical_tvmedium_tvsmall_right_iv;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2116d = (RelativeLayout) view.findViewById(R.id.item_bg);
        this.f2117e = (TextView) view.findViewById(R.id.TextView1);
        this.f2118f = (TextView) view.findViewById(R.id.TextView2);
        this.f2119g = (ImageView) view.findViewById(R.id.ImageView1);
        this.f2119g.setVisibility(8);
        this.f2118f.setTextColor(-7829368);
        if (((EtymaFreqActivity) this.f542a.f532a).f697b.m759c().m1385b()) {
            this.f2117e.setTextColor(-3355444);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        int size;
        Integer num = (Integer) this.f544c;
        EtymaFreqActivity etymaFreqActivity = (EtymaFreqActivity) this.f542a.f532a;
        C0575o c0575oM1366e = etymaFreqActivity.f697b.m761e().m1366e(num.intValue() - 1);
        MyApplication myApplication = etymaFreqActivity.f697b;
        int i = MyApplication.f546b.getInt("etyma_frequency_type", 1);
        if (i == 4) {
            size = ((List) etymaFreqActivity.f700e.get(num)).size();
        } else {
            size = i == 5 ? ((List) etymaFreqActivity.f699d.get(num)).size() : ((List) etymaFreqActivity.f698c.get(num)).size();
        }
        this.f2117e.setText(String.valueOf(new String(c0575oM1366e.getWord())) + "-" + size);
        this.f2118f.setText(new String(c0575oM1366e.getMeaning()));
        this.f2118f.setVisibility(0);
    }
}
