package com.ghosun.dict.activity;

import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0503i;
import com.ghosun.dict.p031f.C0555al;
import com.ghosun.dict.p031f.C0559ap;
import java.util.Random;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dj */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0334dj extends AsyncTask<Object, Object, Object> {

    /* JADX INFO: renamed from: a */
    ProgressDialog f1723a;

    /* JADX INFO: renamed from: b */
    C0555al f1724b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ WordCardLibChooseActivity f1725c;

    public AsyncTaskC0334dj(WordCardLibChooseActivity wordCardLibChooseActivity, C0555al c0555al) {
        this.f1725c = wordCardLibChooseActivity;
        this.f1724b = c0555al;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        C0476a c0476aM760d = this.f1725c.f1205a.m760d();
        C0503i c0503iM758b = this.f1725c.f1205a.m758b();
        int size = c0503iM758b.f2066e.size();
        this.f1724b.count = size;
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            int iM1308c = c0476aM760d.m1308c(((C0559ap) c0503iM758b.f2066e.get(i)).word.getBytes());
            if (iM1308c >= 0) {
                iArr[i] = iM1308c;
            } else {
                iArr[i] = -1;
            }
        }
        Random random = new Random();
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int iNextInt = random.nextInt(iArr.length);
            int i3 = iArr[i2];
            iArr[i2] = iArr[iNextInt];
            iArr[iNextInt] = i3;
        }
        C0235l c0235l = new C0235l(this.f1725c.f1206b);
        return Boolean.valueOf(c0235l.m700a(new C0335dk(this, iArr, c0235l.m860n(MyApplication.f617n.gu_id))));
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        this.f1723a.dismiss();
        if (((Boolean) obj).booleanValue()) {
            new C0235l(this.f1725c.f1206b).m849d(MyApplication.f617n.gu_id);
            MyApplication.f546b.edit().putString("WordCardLibChoose_Name", this.f1724b.title).commit();
        } else {
            Toast.makeText(this.f1725c.f1206b, "失败", 0).show();
        }
        this.f1725c.finish();
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        this.f1723a = ProgressDialog.show(this.f1725c.f1206b, "添加词库", "正在添加词库，会有些慢，请稍等...");
    }
}
