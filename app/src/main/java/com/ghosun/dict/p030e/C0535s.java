package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.dict.e.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0535s extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    TextView f2164d;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_synonymtitle;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2164d = (TextView) view.findViewById(R.id.TextView1);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        String str = (String) this.f544c;
        this.f2164d.setText("第");
        this.f2164d.append(str);
        this.f2164d.append("组同义词");
    }
}
