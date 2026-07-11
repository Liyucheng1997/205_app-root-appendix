package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0230g;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0530n;
import com.ghosun.dict.p031f.C0583w;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class NetLibActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f891a;

    /* JADX INFO: renamed from: b */
    C0230g f892b;

    /* JADX INFO: renamed from: c */
    Context f893c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f894d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f895e;

    /* JADX INFO: renamed from: f */
    private TextView f896f;

    /* JADX INFO: renamed from: g */
    private ImageButton f897g;

    /* JADX INFO: renamed from: h */
    private Button f898h;

    /* JADX INFO: renamed from: i */
    private ListView f899i;

    /* JADX INFO: renamed from: j */
    C0206a f900j;

    /* JADX INFO: renamed from: a */
    private void m970a() {
        AsyncTaskC0281bk asyncTaskC0281bk = new AsyncTaskC0281bk(this, this.f893c, false);
        asyncTaskC0281bk.m708a("platType", "1");
        asyncTaskC0281bk.f565i = "http://dict.dicts.cn/dict/service/Dict/GetNetDictAddr.svc";
        asyncTaskC0281bk.m710a();
    }

    /* JADX INFO: renamed from: a */
    private void m972a(C0583w c0583w) {
        new AlertDialog.Builder(this.f893c).setTitle("确定下载(" + c0583w.nd_name + ")么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0278bh(this, c0583w)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m974b(C0583w c0583w) {
        String str = String.valueOf(MyApplication.f547c) + FilePathGenerator.ANDROID_DIR_SEP + c0583w.nd_code;
        c0583w.state = 3;
        this.f892b.m811a(c0583w.nd_id, c0583w.state);
        this.f900j.notifyDataSetChanged();
        new AsyncTaskC0280bj(this, c0583w).execute(0);
    }

    /* JADX INFO: renamed from: c */
    private void m975c(C0583w c0583w) {
        new File(c0583w.filePath).delete();
        new File(String.valueOf(MyApplication.f547c) + FilePathGenerator.ANDROID_DIR_SEP + c0583w.nd_code).delete();
        if (c0583w.state == 4) {
            c0583w.state = 5;
        } else {
            c0583w.state = 0;
        }
        this.f892b.m811a(c0583w.nd_id, c0583w.state);
        this.f900j.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        C0583w c0583w = (C0583w) this.f900j.getItem(((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position);
        switch (menuItem.getItemId()) {
            case 0:
                m972a(c0583w);
                break;
            case 1:
                m974b(c0583w);
                break;
            case 2:
                m975c(c0583w);
                break;
        }
        return super.onContextItemSelected(menuItem);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f891a = (MyApplication) getApplicationContext();
        this.f893c = this;
        this.f892b = new C0230g(this.f893c);
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f894d = (LinearLayout) findViewById(R.id.background);
        this.f894d.setBackgroundResource(myApplication.m759c().m1380a());
        this.f895e = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f895e.setBackgroundResource(myApplication.m759c().f2039b);
        this.f896f = (TextView) findViewById(R.id.titlebar_center);
        this.f896f.setText("下载字典库");
        this.f896f.setVisibility(0);
        this.f897g = (ImageButton) findViewById(R.id.titlebar_left);
        this.f897g.setVisibility(0);
        this.f897g.setOnClickListener(this);
        this.f898h = (Button) findViewById(R.id.titlebar_right);
        this.f898h.setBackgroundResource(myApplication.m759c().f2041d);
        this.f898h.setText(ConstantsUI.PREF_FILE_PATH);
        this.f898h.setVisibility(8);
        this.f898h.setOnClickListener(this);
        this.f899i = (ListView) findViewById(R.id.ListView1);
        this.f900j = new C0206a(this, this.f899i, C0530n.class);
        this.f899i.setAdapter((ListAdapter) this.f900j);
        this.f899i.setOnItemClickListener(this);
        this.f899i.setOnCreateContextMenuListener(this);
        this.f899i.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f899i.setDividerHeight(1);
        Toast.makeText(this.f893c, "长按有更多操作", 0).show();
        m970a();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        switch (((C0583w) this.f900j.getItem(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position)).state) {
            case 0:
                contextMenu.add(0, 0, 0, "下载压缩包");
                break;
            case 1:
                contextMenu.add(0, 0, 0, "重新下载压缩包");
                break;
            case 2:
                contextMenu.add(0, 0, 0, "重新下载压缩包");
                contextMenu.add(0, 1, 0, "解压压缩包");
                contextMenu.add(0, 2, 0, "删除压缩包");
                break;
            case 3:
                contextMenu.add(0, 1, 0, "重新解压压缩包");
                break;
            case 4:
                contextMenu.add(0, 0, 0, "重新下载压缩包");
                contextMenu.add(0, 1, 0, "重新解压压缩包");
                contextMenu.add(0, 2, 0, "删除压缩包");
                break;
            case 5:
                contextMenu.add(0, 0, 0, "下载压缩包");
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0583w c0583w = (C0583w) this.f900j.getItem(i);
        switch (c0583w.state) {
            case 0:
                m972a(c0583w);
                break;
            case 2:
                m974b(c0583w);
                break;
        }
    }
}
