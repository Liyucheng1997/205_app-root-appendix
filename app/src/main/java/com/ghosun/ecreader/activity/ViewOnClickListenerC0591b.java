package com.ghosun.ecreader.activity;

import android.view.View;
import com.ghosun.dict.R;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.b */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0591b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ContentsActivity f2385a;

    ViewOnClickListenerC0591b(ContentsActivity contentsActivity) {
        this.f2385a = contentsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ButtonTitleBarLeft /* 2131099838 */:
                this.f2385a.finish();
                break;
        }
    }
}
