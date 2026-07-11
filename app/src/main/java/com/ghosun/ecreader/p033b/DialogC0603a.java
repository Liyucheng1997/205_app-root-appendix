package com.ghosun.ecreader.p033b;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0581u;
import com.ghosun.ecreader.activity.ReadAvtivity;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.a */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0603a extends Dialog implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    private ListView f2402a;

    /* JADX INFO: renamed from: b */
    ReadAvtivity f2403b;

    /* JADX INFO: renamed from: c */
    private Handler f2404c;

    /* JADX INFO: renamed from: d */
    private C0604b f2405d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f2406e;

    public DialogC0603a(ReadAvtivity readAvtivity, List list, Handler handler) {
        super(readAvtivity);
        this.f2403b = readAvtivity;
        this.f2404c = handler;
        this.f2405d = new C0604b(this, readAvtivity, list);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setTitle("我的书签");
        setContentView(R.layout.dialog_mark);
        this.f2406e = (LinearLayout) findViewById(R.id.LinearLayout);
        this.f2402a = (ListView) findViewById(R.id.markid);
        this.f2402a.setAdapter((ListAdapter) this.f2405d);
        this.f2402a.setOnItemClickListener(this);
        this.f2406e.setBackgroundColor(this.f2403b.f2327a.m759c().m1385b() ? -1 : -16777216);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0581u c0581uM1490a = this.f2405d.getItem(i);
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putSerializable("MarkVo", c0581uM1490a);
        message.setData(bundle);
        message.what = 1;
        this.f2404c.sendMessage(message);
        dismiss();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            dismiss();
        }
        return super.onKeyUp(i, keyEvent);
    }
}
