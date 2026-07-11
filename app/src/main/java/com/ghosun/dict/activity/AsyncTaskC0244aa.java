package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p025b.C0460n;

/* JADX INFO: renamed from: com.ghosun.dict.activity.aa */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0244aa extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MainSettingActivity f1591m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0244aa(MainSettingActivity mainSettingActivity, Context context, boolean z) {
        super(context, z);
        this.f1591m = mainSettingActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0460n c0460n = new C0460n();
        c0460n.m1a((String) this.f568l);
        if (c0460n.f2d != 1) {
            Toast.makeText(this.f1591m.f786c, c0460n.f3e, 0).show();
            return;
        }
        if (c0460n.f1897a != null) {
            this.f1591m.f798o.setVisibility(0);
            if (c0460n.f1897a.nt_id > MyApplication.f546b.getInt("GetNewestNotice_lastId2", 0)) {
                this.f1591m.f798o.setTextColor(-65536);
            } else {
                this.f1591m.f798o.setTextColor(-16777216);
            }
            MyApplication.f546b.edit().putInt("GetNewestNotice_lastId1", c0460n.f1897a.nt_id).putString("GetNewestNotice_lastTitle", c0460n.f1897a.nt_title).putLong("GetNewestNotice_lastTime", System.currentTimeMillis()).commit();
        }
    }
}
