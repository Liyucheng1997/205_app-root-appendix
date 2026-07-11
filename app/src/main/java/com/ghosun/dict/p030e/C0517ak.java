package com.ghosun.dict.p030e;

import android.view.View;
import android.widget.Button;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WordCardSpellWordActivity;

/* JADX INFO: renamed from: com.ghosun.dict.e.ak */
/* JADX INFO: loaded from: classes.dex */
public final class C0517ak extends AbstractC0207b {

    /* JADX INFO: renamed from: d */
    Button f2105d;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.gridview_wordcardspellword;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        this.f2105d = (Button) view.findViewById(R.id.button1);
        WordCardSpellWordActivity wordCardSpellWordActivity = (WordCardSpellWordActivity) this.f542a.f532a;
        this.f2105d.setBackgroundResource(wordCardSpellWordActivity.f1383a.m759c().f2041d);
        this.f2105d.setOnClickListener(wordCardSpellWordActivity.f1384b);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        this.f2105d.setText((String) this.f544c);
    }
}
