package com.ghosun.ecreader.activity;

import android.view.View;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.g */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0596g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialWordListActivity f2391a;

    ViewOnClickListenerC0596g(SpecialWordListActivity specialWordListActivity) {
        this.f2391a = specialWordListActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ButtonTitleBarLeft /* 2131099838 */:
                this.f2391a.finish();
                break;
        }
    }
}
