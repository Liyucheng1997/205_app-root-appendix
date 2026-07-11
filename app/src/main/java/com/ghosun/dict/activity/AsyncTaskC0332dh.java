package com.ghosun.dict.activity;

import android.app.ProgressDialog;
import android.os.AsyncTask;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p031f.C0555al;
import java.util.Random;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dh */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0332dh extends AsyncTask<Object, Object, Object> {

    /* JADX INFO: renamed from: a */
    ProgressDialog f1717a;

    /* JADX INFO: renamed from: b */
    C0555al f1718b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ WordCardLibChooseActivity f1719c;

    public AsyncTaskC0332dh(WordCardLibChooseActivity wordCardLibChooseActivity, C0555al c0555al) {
        this.f1719c = wordCardLibChooseActivity;
        this.f1718b = c0555al;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        int[] iArrM1325l = null;
        switch (((Integer) objArr[0]).intValue()) {
            case 0:
                iArrM1325l = this.f1719c.f1205a.m760d().m1322i();
                break;
            case 1:
                iArrM1325l = this.f1719c.f1205a.m760d().m1321h();
                break;
            case 2:
                iArrM1325l = this.f1719c.f1205a.m760d().m1319g();
                break;
            case 3:
                iArrM1325l = this.f1719c.f1205a.m760d().m1317f();
                break;
            case 4:
                iArrM1325l = this.f1719c.f1205a.m760d().m1315e();
                break;
            case 5:
                iArrM1325l = this.f1719c.f1205a.m760d().m1323j();
                break;
            case 6:
                iArrM1325l = this.f1719c.f1205a.m760d().m1324k();
                break;
            case 7:
                iArrM1325l = this.f1719c.f1205a.m760d().m1326m();
                break;
            case 8:
                iArrM1325l = this.f1719c.f1205a.m760d().m1325l();
                break;
        }
        Random random = new Random();
        for (int i = 0; i < iArrM1325l.length; i++) {
            int iNextInt = random.nextInt(iArrM1325l.length);
            int i2 = iArrM1325l[i];
            iArrM1325l[i] = iArrM1325l[iNextInt];
            iArrM1325l[iNextInt] = i2;
        }
        C0235l c0235l = new C0235l(this.f1719c.f1206b);
        return Boolean.valueOf(c0235l.m700a(new C0333di(this, iArrM1325l, c0235l.m860n(MyApplication.f617n.gu_id))));
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        this.f1717a.dismiss();
        if (((Boolean) obj).booleanValue()) {
            new C0235l(this.f1719c.f1206b).m849d(MyApplication.f617n.gu_id);
            MyApplication.f546b.edit().putString("WordCardLibChoose_Name", this.f1718b.title).commit();
        } else {
            Toast.makeText(this.f1719c.f1206b, "失败", 0).show();
        }
        this.f1719c.finish();
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        this.f1717a = ProgressDialog.show(this.f1719c.f1206b, "添加词库", "正在添加词库，会有些慢，请稍等...");
    }
}
