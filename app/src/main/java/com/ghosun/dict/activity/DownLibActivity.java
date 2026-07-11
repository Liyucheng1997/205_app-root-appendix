package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0230g;
import com.ghosun.dict.p030e.C0519c;
import com.ghosun.dict.p031f.C0583w;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DownLibActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f678a;

    /* JADX INFO: renamed from: b */
    private Context f679b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f680c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f681d;

    /* JADX INFO: renamed from: e */
    private TextView f682e;

    /* JADX INFO: renamed from: f */
    private ImageButton f683f;

    /* JADX INFO: renamed from: g */
    private Button f684g;

    /* JADX INFO: renamed from: h */
    private ListView f685h;

    /* JADX INFO: renamed from: i */
    C0206a f686i;

    /* JADX INFO: renamed from: j */
    private C0230g f687j;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        C0583w c0583w = (C0583w) this.f686i.getItem(((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position);
        switch (menuItem.getItemId()) {
            case 0:
                c0583w.isInit = !c0583w.isInit;
                MyApplication.f546b.edit().putBoolean(c0583w.nd_code, c0583w.isInit).commit();
                break;
            case 1:
                this.f687j.m813b(c0583w.nd_id);
                this.f686i.m684c(c0583w);
                break;
        }
        this.f686i.notifyDataSetChanged();
        return super.onContextItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f678a = (MyApplication) getApplicationContext();
        this.f679b = this;
        this.f687j = new C0230g(this.f679b);
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        this.f680c = (LinearLayout) findViewById(R.id.background);
        this.f680c.setBackgroundResource(this.f678a.m759c().m1380a());
        this.f681d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f681d.setBackgroundResource(this.f678a.m759c().f2039b);
        this.f682e = (TextView) findViewById(R.id.titlebar_center);
        this.f682e.setText("加载字典库");
        this.f682e.setVisibility(0);
        this.f683f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f683f.setVisibility(0);
        this.f683f.setOnClickListener(this);
        this.f684g = (Button) findViewById(R.id.titlebar_right);
        this.f684g.setBackgroundResource(this.f678a.m759c().f2041d);
        this.f684g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f684g.setVisibility(8);
        this.f684g.setOnClickListener(this);
        this.f685h = (ListView) findViewById(R.id.ListView1);
        this.f686i = new C0206a(this, this.f685h, C0519c.class);
        this.f685h.setAdapter((ListAdapter) this.f686i);
        this.f685h.setOnItemClickListener(this);
        this.f685h.setOnCreateContextMenuListener(this);
        this.f685h.setDivider(getResources().getDrawable(this.f678a.m759c().m1386c()));
        this.f685h.setDividerHeight(1);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int i = ((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position;
        if (i == 0 || i == 1 || i == this.f686i.getCount() - 1) {
            return;
        }
        contextMenu.add(0, 0, 0, ((C0583w) this.f686i.getItem(i)).isInit ? "卸载" : "加载");
        contextMenu.add(0, 1, 0, "删除");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (i == 0) {
            startActivity(new Intent(this.f679b, (Class<?>) DownVoiceActivity.class));
            return;
        }
        if (i != 1) {
            if (i == this.f686i.getCount() - 1) {
                startActivity(new Intent(this.f679b, (Class<?>) NetLibActivity.class));
            } else {
                C0583w c0583w = (C0583w) this.f686i.getItem(i);
                new AlertDialog.Builder(this.f679b).setTitle("确定" + (c0583w.isInit ? "卸载" : "加载") + "离线词库么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0270b(this, c0583w)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
            }
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f686i.m672a();
        C0583w c0583w = new C0583w();
        c0583w.nd_name = "下载常用词离线语音包";
        this.f686i.m674a(c0583w);
        C0583w c0583w2 = new C0583w();
        c0583w2.nd_name = "图片素材地址库 (内置)";
        this.f686i.m674a(c0583w2);
        List listM810a = this.f687j.m810a();
        for (int i = 0; i < listM810a.size(); i++) {
            C0583w c0583w3 = (C0583w) listM810a.get(i);
            c0583w3.isInit = MyApplication.f546b.getBoolean(c0583w3.nd_code, false);
            this.f686i.m674a(c0583w3);
        }
        C0583w c0583w4 = new C0583w();
        c0583w4.nd_name = "更多离线字典库...";
        this.f686i.m674a(c0583w4);
        this.f686i.notifyDataSetChanged();
    }
}
