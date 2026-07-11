package com.ghosun.dict.activity;

import android.content.Context;
import android.widget.Toast;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p031f.C0583w;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bi */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0279bi extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DialogInterfaceOnClickListenerC0278bh f1639m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ C0583w f1640n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0279bi(DialogInterfaceOnClickListenerC0278bh dialogInterfaceOnClickListenerC0278bh, Context context, boolean z, C0583w c0583w) {
        super(context, z);
        this.f1639m = dialogInterfaceOnClickListenerC0278bh;
        this.f1640n = c0583w;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        if (num.intValue() != 1) {
            this.f1640n.state = 0;
            this.f1639m.f1637a.f892b.m811a(this.f1640n.nd_id, this.f1640n.state);
            this.f1639m.f1637a.f900j.notifyDataSetChanged();
        } else {
            if (!new File(this.f567k).exists()) {
                this.f1640n.state = 0;
                this.f1639m.f1637a.f892b.m811a(this.f1640n.nd_id, this.f1640n.state);
                this.f1639m.f1637a.f900j.notifyDataSetChanged();
                Toast.makeText(this.f1639m.f1637a.f893c, "下载失败.", 0).show();
                return;
            }
            this.f1640n.state = 2;
            this.f1640n.old_version = this.f1640n.nd_version;
            this.f1639m.f1637a.f892b.m813b(this.f1640n.nd_id);
            this.f1639m.f1637a.f892b.m812a(this.f1640n);
            this.f1639m.f1637a.f900j.notifyDataSetChanged();
            this.f1639m.f1637a.m974b(this.f1640n);
            Toast.makeText(this.f1639m.f1637a.f893c, "下载成功,正在解压", 1).show();
        }
    }
}
