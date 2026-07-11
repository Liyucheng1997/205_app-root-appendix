package com.ghosun.dict.activity;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ghosun.dict.activity.j */
/* JADX INFO: loaded from: classes.dex */
class C0429j implements Comparator<Map.Entry> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ RunnableC0405g f1848a;

    C0429j(RunnableC0405g runnableC0405g) {
        this.f1848a = runnableC0405g;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Map.Entry entry, Map.Entry entry2) {
        List list = (List) entry.getValue();
        List list2 = (List) entry2.getValue();
        if (list.size() < list2.size()) {
            return 1;
        }
        return list.size() == list2.size() ? 0 : -1;
    }
}
