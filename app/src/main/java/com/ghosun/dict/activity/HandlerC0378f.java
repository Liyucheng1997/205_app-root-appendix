package com.ghosun.dict.activity;

import android.os.Handler;
import android.os.Message;
import com.ghosun.dict.MyApplication;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ghosun.dict.activity.f */
/* JADX INFO: loaded from: classes.dex */
class HandlerC0378f extends Handler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ EtymaFreqActivity f1792a;

    HandlerC0378f(EtymaFreqActivity etymaFreqActivity) {
        this.f1792a = etymaFreqActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = 0;
        switch (message.what) {
            case 1:
                int i2 = MyApplication.f546b.getInt("etyma_frequency_type", 1);
                if (i2 == 1) {
                    this.f1792a.f713r.setChecked(true);
                } else {
                    this.f1792a.f713r.setChecked(false);
                }
                if (i2 == 2) {
                    this.f1792a.f714s.setChecked(true);
                } else {
                    this.f1792a.f714s.setChecked(false);
                }
                if (i2 == 3) {
                    this.f1792a.f715t.setChecked(true);
                } else {
                    this.f1792a.f715t.setChecked(false);
                }
                if (i2 == 4) {
                    this.f1792a.f716u.setChecked(true);
                } else {
                    this.f1792a.f716u.setChecked(false);
                }
                if (i2 == 5) {
                    this.f1792a.f717v.setChecked(true);
                } else {
                    this.f1792a.f717v.setChecked(false);
                }
                ArrayList arrayList = new ArrayList();
                if (i2 == 1) {
                    int size = this.f1792a.f698c.size() < 100 ? this.f1792a.f698c.size() : 100;
                    for (Map.Entry entry : (Iterable<Map.Entry>) (Object) this.f1792a.f701f) {
                        i++;
                        if (i <= size) {
                            arrayList.add(Integer.valueOf(((Integer) entry.getKey()).intValue()));
                        } else {
                            this.f1792a.f708m.setText("高频词根1");
                        }
                    }
                    this.f1792a.f708m.setText("高频词根1");
                } else if (i2 == 2) {
                    int size2 = this.f1792a.f698c.size() < 200 ? this.f1792a.f698c.size() : 200;
                    for (Map.Entry entry2 : (Iterable<Map.Entry>) (Object) this.f1792a.f701f) {
                        i++;
                        if (i > 100) {
                            if (i <= size2) {
                                arrayList.add(Integer.valueOf(((Integer) entry2.getKey()).intValue()));
                            } else {
                                this.f1792a.f708m.setText("高频词根2");
                            }
                        }
                    }
                    this.f1792a.f708m.setText("高频词根2");
                } else if (i2 == 3) {
                    int size3 = this.f1792a.f698c.size() < 300 ? this.f1792a.f698c.size() : 300;
                    for (Map.Entry entry3 : (Iterable<Map.Entry>) (Object) this.f1792a.f701f) {
                        i++;
                        if (i > 200) {
                            if (i <= size3) {
                                arrayList.add(Integer.valueOf(((Integer) entry3.getKey()).intValue()));
                            } else {
                                this.f1792a.f708m.setText("高频词根3");
                            }
                        }
                    }
                    this.f1792a.f708m.setText("高频词根3");
                } else if (i2 == 4) {
                    int size4 = this.f1792a.f700e.size() < 30 ? this.f1792a.f700e.size() : 30;
                    for (Map.Entry entry4 : (Iterable<Map.Entry>) (Object) this.f1792a.f703h) {
                        i++;
                        if (i <= size4) {
                            arrayList.add(Integer.valueOf(((Integer) entry4.getKey()).intValue()));
                        } else {
                            this.f1792a.f708m.setText("高频前缀");
                        }
                    }
                    this.f1792a.f708m.setText("高频前缀");
                } else {
                    int size5 = this.f1792a.f699d.size() < 30 ? this.f1792a.f699d.size() : 30;
                    for (Map.Entry entry5 : (Iterable<Map.Entry>) (Object) this.f1792a.f702g) {
                        i++;
                        if (i <= size5) {
                            arrayList.add(Integer.valueOf(((Integer) entry5.getKey()).intValue()));
                        } else {
                            this.f1792a.f708m.setText("高频后缀");
                        }
                    }
                    this.f1792a.f708m.setText("高频后缀");
                }
                this.f1792a.f712q.m676a((List) arrayList);
                break;
        }
        super.handleMessage(message);
    }
}
