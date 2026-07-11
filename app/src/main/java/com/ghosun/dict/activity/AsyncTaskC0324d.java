package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p031f.C0572l;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.d */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0324d extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DialogInterfaceOnClickListenerC0297c f1699m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ C0572l f1700n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0324d(DialogInterfaceOnClickListenerC0297c dialogInterfaceOnClickListenerC0297c, Context context, boolean z, C0572l c0572l) {
        super(context, z);
        this.f1699m = dialogInterfaceOnClickListenerC0297c;
        this.f1700n = c0572l;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            this.f1700n.state = 0;
            MyApplication.f546b.edit().putInt("downvoice_state_" + this.f1700n.num, this.f1700n.state).commit();
            this.f1699m.f1663a.f696i.notifyDataSetChanged();
        } else {
            if (!new File(this.f1700n.path).exists()) {
                this.f1700n.state = 0;
                MyApplication.f546b.edit().putInt("downvoice_state_" + this.f1700n.num, this.f1700n.state).commit();
                this.f1699m.f1663a.f696i.notifyDataSetChanged();
                Toast.makeText(this.f1699m.f1663a.f689b, "下载失败.", 0).show();
                return;
            }
            this.f1700n.state = 2;
            MyApplication.f546b.edit().putInt("downvoice_state_" + this.f1700n.num, this.f1700n.state).commit();
            this.f1699m.f1663a.f696i.notifyDataSetChanged();
            this.f1699m.f1663a.m888b(this.f1700n);
            Toast.makeText(this.f1699m.f1663a.f689b, "下载成功,正在解压", 1).show();
        }
    }
}
