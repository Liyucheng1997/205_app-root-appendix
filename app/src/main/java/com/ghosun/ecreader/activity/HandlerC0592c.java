package com.ghosun.ecreader.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import com.ghosun.dict.p023a.C0224a;
import com.ghosun.dict.p023a.C0229f;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.dict.p031f.C0581u;
import com.ghosun.ecreader.p035d.C0613a;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.c */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0592c extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ReadAvtivity f2386a;

    HandlerC0592c(ReadAvtivity readAvtivity) {
        this.f2386a = readAvtivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Bundle data = message.getData();
        switch (message.what) {
            case 1:
                C0581u c0581u = (C0581u) data.getSerializable("MarkVo");
                C0224a c0224a = new C0224a(this.f2386a.f2329c);
                C0564d c0564dM787c = c0224a.m787c(c0581u.bookId);
                c0224a.close();
                if (c0564dM787c != null) {
                    this.f2386a.f2327a.f629m = c0564dM787c;
                    this.f2386a.f2327a.f629m.readedChapter = c0581u.readedChapter;
                    this.f2386a.f2327a.f629m.readedPosition = c0581u.readedPosition;
                    if (!C0613a.m1514a(this.f2386a.f2327a.f629m)) {
                        Toast.makeText(this.f2386a.f2329c, "book error or not exist", 0).show();
                        this.f2386a.finish();
                    } else {
                        this.f2386a.f2332f.m1429a(this.f2386a.f2327a.f629m);
                        try {
                            this.f2386a.f2332f.m1427a(this.f2386a.f2327a.f629m.readedPosition);
                            this.f2386a.m1462d();
                            this.f2386a.f2332f.m1433c();
                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(this.f2386a.f2329c, "打开电子书失败", 0).show();
                            this.f2386a.finish();
                        }
                        this.f2386a.f2332f.m1428a(this.f2386a.f2334h.getBitmaps());
                        this.f2386a.f2334h.setBitmaps(false);
                        this.f2386a.f2334h.m1445a();
                        this.f2386a.f2334h.postInvalidate();
                        this.f2386a.f2336j.setText(this.f2386a.m1464e());
                    }
                } else {
                    C0229f c0229f = new C0229f(this.f2386a.f2329c);
                    c0229f.m809b(c0581u.f0id);
                    c0229f.close();
                    Toast.makeText(this.f2386a.f2329c, "书签已失效", 0).show();
                }
                break;
            case 2:
                this.f2386a.f2347u = data.getInt("markid");
                this.f2386a.f2348v = data.getInt("pos");
                this.f2386a.f2345s.setVisibility(-1 == this.f2386a.f2347u ? 8 : 0);
                break;
            case 3:
                this.f2386a.f2332f.m1433c();
                this.f2386a.f2332f.m1428a(this.f2386a.f2334h.getBitmaps());
                this.f2386a.f2334h.setBitmaps(false);
                this.f2386a.f2334h.m1445a();
                this.f2386a.f2334h.postInvalidate();
                this.f2386a.f2336j.setText(this.f2386a.m1464e());
                break;
        }
    }
}
