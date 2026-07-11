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
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0520d;
import com.ghosun.dict.p031f.C0572l;
import com.p013a.C0203d;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class DownVoiceActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f688a;

    /* JADX INFO: renamed from: b */
    Context f689b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f690c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f691d;

    /* JADX INFO: renamed from: e */
    private TextView f692e;

    /* JADX INFO: renamed from: f */
    private ImageButton f693f;

    /* JADX INFO: renamed from: g */
    private Button f694g;

    /* JADX INFO: renamed from: h */
    private ListView f695h;

    /* JADX INFO: renamed from: i */
    C0206a f696i;

    /* JADX INFO: renamed from: a */
    private void m886a(C0572l c0572l) {
        new AlertDialog.Builder(this.f689b).setTitle("确定下载离线语音么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0297c(this, c0572l)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m888b(C0572l c0572l) {
        c0572l.state = 3;
        MyApplication.f546b.edit().putInt("downvoice_state_" + c0572l.num, c0572l.state).commit();
        this.f696i.notifyDataSetChanged();
        new AsyncTaskC0351e(this, c0572l).execute(0);
    }

    /* JADX INFO: renamed from: c */
    private void m889c(C0572l c0572l) {
        new File(c0572l.path).delete();
        if (c0572l.state == 4) {
            c0572l.state = 5;
        } else {
            c0572l.state = 0;
        }
        MyApplication.f546b.edit().putInt("downvoice_state_" + c0572l.num, c0572l.state).commit();
        this.f696i.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        C0572l c0572l = (C0572l) this.f696i.getItem(((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position);
        switch (menuItem.getItemId()) {
            case 0:
                m886a(c0572l);
                break;
            case 1:
                m888b(c0572l);
                break;
            case 2:
                m889c(c0572l);
                break;
        }
        return super.onContextItemSelected(menuItem);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f688a = (MyApplication) getApplication();
        this.f689b = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_vertical_tv_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f690c = (LinearLayout) findViewById(R.id.background);
        this.f690c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f691d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f691d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f692e = (TextView) findViewById(R.id.titlebar_center);
        this.f692e.setText("下载语音包");
        this.f692e.setVisibility(0);
        this.f693f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f693f.setVisibility(0);
        this.f693f.setOnClickListener(this);
        this.f694g = (Button) findViewById(R.id.titlebar_right);
        this.f694g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f694g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f694g.setVisibility(8);
        this.f694g.setOnClickListener(this);
        this.f695h = (ListView) findViewById(R.id.ListView1);
        this.f696i = new C0206a(this, this.f695h, C0520d.class);
        this.f695h.setAdapter((ListAdapter) this.f696i);
        this.f695h.setOnItemClickListener(this);
        this.f695h.setOnCreateContextMenuListener(this);
        this.f695h.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f695h.setDividerHeight(1);
        for (int i = 0; i < 10; i++) {
            C0572l c0572l = new C0572l();
            c0572l.num = String.valueOf(i + 1);
            c0572l.url = "http://www.dicts.cn/mp3/all" + c0572l.num + ".zip";
            try {
                c0572l.path = String.valueOf(MyApplication.f554j) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(c0572l.url.getBytes()) + ".zip";
            } catch (Exception e) {
                c0572l.path = ConstantsUI.PREF_FILE_PATH;
                e.printStackTrace();
            }
            c0572l.freshState(MyApplication.f546b);
            this.f696i.m674a(c0572l);
        }
        this.f696i.notifyDataSetChanged();
        Toast.makeText(this.f689b, "长按有更多操作", 0).show();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        C0572l c0572l = (C0572l) this.f696i.getItem(((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position);
        c0572l.freshState(MyApplication.f546b);
        switch (c0572l.state) {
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
        C0572l c0572l = (C0572l) this.f696i.getItem(i);
        c0572l.freshState(MyApplication.f546b);
        switch (c0572l.state) {
            case 0:
                m886a(c0572l);
                break;
            case 2:
                m888b(c0572l);
                break;
        }
    }
}
