package android.support.v4.app;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* JADX INFO: renamed from: android.support.v4.app.ag */
/* JADX INFO: loaded from: classes.dex */
class C0020ag implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ListFragment f68a;

    C0020ag(ListFragment listFragment) {
        this.f68a = listFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f68a.m42a((ListView) adapterView, view, i, j);
    }
}
