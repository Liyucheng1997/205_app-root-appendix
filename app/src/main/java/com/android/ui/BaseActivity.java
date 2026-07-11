package com.android.ui;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public boolean f605a = false;

    /* JADX INFO: renamed from: a */
    public Activity m745a() {
        BaseActivity baseActivity = (BaseActivity) getParent();
        return baseActivity == null ? this : baseActivity.m745a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo746a(Object... objArr);

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        Activity parent = getParent();
        if (parent == null) {
            super.startActivity(intent);
        } else {
            parent.startActivity(intent);
        }
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        Activity parent = getParent();
        if (parent != null) {
            parent.startActivityForResult(intent, i);
            return;
        }
        if (i != -1) {
            this.f605a = true;
        }
        super.startActivityForResult(intent, i);
    }
}
