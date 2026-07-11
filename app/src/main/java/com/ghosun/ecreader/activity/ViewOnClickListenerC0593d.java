package com.ghosun.ecreader.activity;

import android.content.Intent;
import android.view.View;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.d */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0593d implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialWordActivity f2387a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ int f2388b;

    ViewOnClickListenerC0593d(SpecialWordActivity specialWordActivity, int i) {
        this.f2387a = specialWordActivity;
        this.f2388b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent = new Intent(this.f2387a.f2357e, (Class<?>) SpecialWordListActivity.class);
        intent.putExtra("type", this.f2388b);
        intent.putExtra("SpecialWordVo", this.f2387a.f2353a);
        intent.putExtra("File", this.f2387a.f2355c);
        intent.putExtra("pos", this.f2387a.f2356d + 4 + this.f2387a.f2353a.f2204b);
        this.f2387a.startActivity(intent);
    }
}
