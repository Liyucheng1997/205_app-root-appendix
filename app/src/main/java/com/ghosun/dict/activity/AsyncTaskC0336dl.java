package com.ghosun.dict.activity;

import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0476a;
import java.util.Random;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dl */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0336dl extends AsyncTask<Object, Object, Object> {

    /* JADX INFO: renamed from: a */
    ProgressDialog f1729a;

    /* JADX INFO: renamed from: b */
    int f1730b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ WordCardLibChooseCustomActivity f1731c;

    AsyncTaskC0336dl(WordCardLibChooseCustomActivity wordCardLibChooseCustomActivity) {
        this.f1731c = wordCardLibChooseCustomActivity;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        String[] strArrSplit = ((String) objArr[0]).split(",");
        C0476a c0476aM760d = this.f1731c.f1214a.m760d();
        this.f1730b = strArrSplit.length;
        int[] iArr = new int[this.f1730b];
        for (int i = 0; i < this.f1730b; i++) {
            int iM1308c = c0476aM760d.m1308c(strArrSplit[i].getBytes());
            if (iM1308c > 0) {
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
        C0235l c0235l = new C0235l(this.f1731c.f1215b);
        return Boolean.valueOf(c0235l.m700a(new C0337dm(this, iArr, c0235l.m860n(MyApplication.f617n.gu_id))));
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        this.f1729a.dismiss();
        if (((Boolean) obj).booleanValue()) {
            new C0235l(this.f1731c.f1215b).m849d(MyApplication.f617n.gu_id);
            MyApplication.f546b.edit().putString("WordCardLibChoose_Name", "自定义").commit();
        } else {
            Toast.makeText(this.f1731c.f1215b, "失败", 0).show();
        }
        this.f1731c.finish();
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        this.f1729a = ProgressDialog.show(this.f1731c.f1215b, "添加词库", "正在添加词库，会有些慢，请稍等...");
    }
}
