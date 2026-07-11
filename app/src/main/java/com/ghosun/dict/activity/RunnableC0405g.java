package com.ghosun.dict.activity;

import android.os.Message;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p031f.C0575o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.activity.g */
/* JADX INFO: loaded from: classes.dex */
class RunnableC0405g implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ EtymaFreqActivity f1822a;

    RunnableC0405g(EtymaFreqActivity etymaFreqActivity) {
        this.f1822a = etymaFreqActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iM1354a;
        MyApplication myApplication = (MyApplication) this.f1822a.getApplicationContext();
        for (int i : myApplication.m760d().m1313d()) {
            byte[] bArrM1314e = myApplication.m760d().m1314e(i);
            if (bArrM1314e != null && (iM1354a = myApplication.m761e().m1354a(new String(bArrM1314e).toLowerCase())) != -1) {
                ArrayList arrayList = new ArrayList();
                myApplication.m761e().m1357a(iM1354a);
                arrayList.addAll(C0495b.f1997q);
                int i2 = 0;
                while (true) {
                    int i3 = i2;
                    if (i3 < arrayList.size()) {
                        C0575o c0575o = (C0575o) arrayList.get(i3);
                        boolean z = false;
                        if (c0575o.getEtymaId() > 10000) {
                            int iM1354a2 = myApplication.m761e().m1354a(new String(myApplication.m760d().m1314e(c0575o.getEtymaId() - 12589)));
                            if (iM1354a2 != -1) {
                                ArrayList arrayList2 = new ArrayList();
                                myApplication.m761e().m1357a(iM1354a2);
                                arrayList2.addAll(C0495b.f1997q);
                                int i4 = 0;
                                while (true) {
                                    int i5 = i4;
                                    if (i5 >= arrayList2.size()) {
                                        break;
                                    }
                                    C0575o c0575o2 = (C0575o) arrayList2.get(i5);
                                    if (c0575o2.getEtymaId() <= 10000) {
                                        if (c0575o2.getType() == 1) {
                                            List arrayList3 = (List) this.f1822a.f699d.get(Integer.valueOf(c0575o2.getEtymaId()));
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                                this.f1822a.f699d.put(Integer.valueOf(c0575o2.getEtymaId()), arrayList3);
                                            }
                                            arrayList3.add(Integer.valueOf(i));
                                        } else if (c0575o2.getType() == 3) {
                                            List arrayList4 = (List) this.f1822a.f700e.get(Integer.valueOf(c0575o2.getEtymaId()));
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                                this.f1822a.f700e.put(Integer.valueOf(c0575o2.getEtymaId()), arrayList4);
                                            }
                                            arrayList4.add(Integer.valueOf(i));
                                        } else {
                                            List arrayList5 = (List) this.f1822a.f698c.get(Integer.valueOf(c0575o2.getEtymaId()));
                                            if (arrayList5 == null) {
                                                arrayList5 = new ArrayList();
                                                this.f1822a.f698c.put(Integer.valueOf(c0575o2.getEtymaId()), arrayList5);
                                            }
                                            arrayList5.add(Integer.valueOf(i));
                                        }
                                    }
                                    i4 = i5 + 1;
                                }
                                z = true;
                            }
                        }
                        if (!z && c0575o.getEtymaId() <= 10000) {
                            if (c0575o.getType() == 1) {
                                List arrayList6 = (List) this.f1822a.f699d.get(Integer.valueOf(c0575o.getEtymaId()));
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                    this.f1822a.f699d.put(Integer.valueOf(c0575o.getEtymaId()), arrayList6);
                                }
                                arrayList6.add(Integer.valueOf(i));
                            } else if (c0575o.getType() == 3) {
                                List arrayList7 = (List) this.f1822a.f700e.get(Integer.valueOf(c0575o.getEtymaId()));
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                    this.f1822a.f700e.put(Integer.valueOf(c0575o.getEtymaId()), arrayList7);
                                }
                                arrayList7.add(Integer.valueOf(i));
                            } else {
                                List arrayList8 = (List) this.f1822a.f698c.get(Integer.valueOf(c0575o.getEtymaId()));
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                    this.f1822a.f698c.put(Integer.valueOf(c0575o.getEtymaId()), arrayList8);
                                }
                                arrayList8.add(Integer.valueOf(i));
                            }
                        }
                        i2 = i3 + 1;
                    }
                }
            }
        }
        this.f1822a.f701f = new ArrayList(this.f1822a.f698c.entrySet());
        this.f1822a.f702g = new ArrayList(this.f1822a.f699d.entrySet());
        this.f1822a.f703h = new ArrayList(this.f1822a.f700e.entrySet());
        Collections.sort(this.f1822a.f701f, new C0427h(this));
        Collections.sort(this.f1822a.f702g, new C0428i(this));
        Collections.sort(this.f1822a.f703h, new C0429j(this));
        Message message = new Message();
        message.what = 1;
        this.f1822a.f704i.sendMessage(message);
    }
}
