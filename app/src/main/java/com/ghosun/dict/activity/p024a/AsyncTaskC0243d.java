package com.ghosun.dict.activity.p024a;

import android.os.AsyncTask;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p031f.C0575o;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;

/* JADX INFO: renamed from: com.ghosun.dict.activity.a.d */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0243d extends AsyncTask<Integer, Object, String[]> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DialogC0240a f1590a;

    AsyncTaskC0243d(DialogC0240a dialogC0240a) {
        this.f1590a = dialogC0240a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String[] strArr) {
        String str;
        super.onPostExecute(strArr);
        try {
            if (strArr == null) {
                this.f1590a.f1579m.setText(this.f1590a.f1570c);
                return;
            }
            this.f1590a.f1570c = strArr[0];
            this.f1590a.f1579m.setText(this.f1590a.f1570c);
            int iM1354a = ((MyApplication) this.f1590a.f1574h.getApplication()).m761e().m1354a(this.f1590a.f1570c);
            if (iM1354a != -1) {
                this.f1590a.f1579m.setText(new String(((MyApplication) this.f1590a.f1574h.getApplication()).m761e().m1368f(iM1354a).getMeaning()));
                ((MyApplication) this.f1590a.f1574h.getApplication()).m761e().m1357a(iM1354a);
                String str2 = String.valueOf(ConstantsUI.PREF_FILE_PATH) + "\n\n词根：\n";
                for (int i = 0; i < C0495b.f1997q.size(); i++) {
                    C0575o c0575o = (C0575o) C0495b.f1997q.get(i);
                    if (c0575o.getEtymaId() > 10000) {
                        int etymaId = c0575o.getEtymaId() - 12589;
                        c0575o.setWord(((MyApplication) this.f1590a.f1574h.getApplication()).m760d().m1314e(etymaId));
                        c0575o.setMeaning(((MyApplication) this.f1590a.f1574h.getApplication()).m760d().m1316f(etymaId));
                    }
                    str2 = String.valueOf(String.valueOf(String.valueOf(str2) + (i + 1) + ":" + new String(c0575o.getWord()) + " : ") + new String(c0575o.getMeaning())) + SpecilApiUtil.LINE_SEP;
                }
                str = str2;
            } else {
                str = ConstantsUI.PREF_FILE_PATH;
            }
            this.f1590a.f1585s = strArr[1];
            this.f1590a.f1580n.setText(String.valueOf(strArr[1]) + str);
            this.f1590a.f1571d = Integer.valueOf(strArr[2]).intValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String[] doInBackground(Integer... numArr) {
        return ((MyApplication) this.f1590a.f1574h.getApplication()).m760d().m1303a(this.f1590a.f1570c);
    }
}
