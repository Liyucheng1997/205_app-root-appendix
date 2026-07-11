package com.ghosun.dict.activity;

import android.os.AsyncTask;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p027d.p028a.C0479c;
import com.ghosun.dict.p027d.p028a.C0481e;
import com.ghosun.dict.p027d.p028a.C0482f;
import com.ghosun.dict.p027d.p028a.C0484h;
import com.ghosun.dict.p027d.p028a.C0492p;
import com.ghosun.dict.p027d.p028a.C0494r;
import com.ghosun.dict.p031f.C0583w;
import com.p013a.C0204e;
import com.p013a.C0205f;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;

/* JADX INFO: renamed from: com.ghosun.dict.activity.bj */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0280bj extends AsyncTask<Object, Object, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ NetLibActivity f1641a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0583w f1642b;

    AsyncTaskC0280bj(NetLibActivity netLibActivity, C0583w c0583w) {
        this.f1641a = netLibActivity;
        this.f1642b = c0583w;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        return Boolean.valueOf(C0205f.m670a(this.f1642b.filePath, String.valueOf(MyApplication.f547c) + FilePathGenerator.ANDROID_DIR_SEP));
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        C0481e c0481eM775s;
        super.onPostExecute(obj);
        if (((Boolean) obj).booleanValue()) {
            this.f1642b.state = 4;
            this.f1641a.f892b.m811a(this.f1642b.nd_id, this.f1642b.state);
            Toast.makeText(this.f1641a.f893c, "解压成功", 0).show();
            try {
                if (C0204e.m665a(this.f1642b.nd_code, "8EAAA88D-96E6-E0B2-78ED-FEC134270C42")) {
                    C0494r c0494rM765i = this.f1641a.f891a.m765i();
                    if (c0494rM765i != null) {
                        c0494rM765i.m1345c();
                    }
                } else if (C0204e.m665a(this.f1642b.nd_code, "3CC2C276-9346-CDBB-8387-AA355D7B1B3A")) {
                    C0479c c0479cM766j = this.f1641a.f891a.m766j();
                    if (c0479cM766j != null) {
                        c0479cM766j.m1345c();
                    }
                } else if (C0204e.m665a(this.f1642b.nd_code, "D8822D57-9E34-B9E4-C35B-85D05284D810")) {
                    C0484h c0484hM772p = this.f1641a.f891a.m772p();
                    if (c0484hM772p != null) {
                        c0484hM772p.m1345c();
                    }
                } else if (C0204e.m665a(this.f1642b.nd_code, "7C6A0641-8142-9626-B820-0C2A0CF0670E")) {
                    C0492p c0492pM773q = this.f1641a.f891a.m773q();
                    if (c0492pM773q != null) {
                        c0492pM773q.m1345c();
                    }
                } else if (C0204e.m665a(this.f1642b.nd_code, "3A5B2D17-E39A-20AC-E0A5-7DADA2575244")) {
                    C0482f c0482fM776t = this.f1641a.f891a.m776t();
                    if (c0482fM776t != null) {
                        c0482fM776t.m1345c();
                    }
                } else if (C0204e.m665a(this.f1642b.nd_code, "9796F9A3-364A-5EAF-41C3-39AB686E1342") && (c0481eM775s = this.f1641a.f891a.m775s()) != null) {
                    c0481eM775s.m1345c();
                }
            } catch (Exception e) {
            }
        } else {
            new File(this.f1642b.filePath).delete();
            this.f1642b.state = 0;
            this.f1641a.f892b.m811a(this.f1642b.nd_id, this.f1642b.state);
            Toast.makeText(this.f1641a.f893c, "解压失败", 0).show();
        }
        this.f1641a.f900j.notifyDataSetChanged();
    }
}
