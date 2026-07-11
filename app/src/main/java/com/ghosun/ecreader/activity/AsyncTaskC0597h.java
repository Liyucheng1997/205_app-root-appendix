package com.ghosun.ecreader.activity;

import android.os.AsyncTask;
import com.ghosun.dict.p031f.C0553aj;
import com.p013a.C0204e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.h */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0597h extends AsyncTask<Object, Object, List> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialWordListActivity f2392a;

    AsyncTaskC0597h(SpecialWordListActivity specialWordListActivity) {
        this.f2392a = specialWordListActivity;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List doInBackground(Object... objArr) {
        if (this.f2392a.f2363a == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f2392a.f2368f.f2201I.size();
        while (this.f2392a.f2363a < size) {
            int iIntValue = ((Integer) this.f2392a.f2368f.f2201I.get(this.f2392a.f2363a)).intValue();
            String strM1519a = this.f2392a.f2365c.m1519a(iIntValue, this.f2392a.f2367e);
            this.f2392a.f2363a++;
            if (!C0204e.m666a(strM1519a)) {
                C0553aj c0553aj = (C0553aj) this.f2392a.f2368f.f2202J.get(Integer.valueOf(iIntValue));
                c0553aj.f2230b = strM1519a;
                arrayList.add(c0553aj);
                if (arrayList.size() >= 50) {
                    break;
                }
            }
        }
        if (arrayList.size() < 50) {
            this.f2392a.f2363a = -1;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(List list) {
        super.onPostExecute(list);
        if (list == null || list.size() == 0) {
            return;
        }
        this.f2392a.f2375m.m1483a(list);
        this.f2392a.f2364b = true;
    }
}
