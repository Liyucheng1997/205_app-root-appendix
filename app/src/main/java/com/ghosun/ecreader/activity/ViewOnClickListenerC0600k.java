package com.ghosun.ecreader.activity;

import android.view.View;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.k */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0600k implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialWordPostiontListActivity f2397a;

    ViewOnClickListenerC0600k(SpecialWordPostiontListActivity specialWordPostiontListActivity) {
        this.f2397a = specialWordPostiontListActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ButtonTitleBarLeft /* 2131099838 */:
                this.f2397a.finish();
                break;
        }
    }
}
