package com.ghosun.dict.activity;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.android.p014a.C0206a;
import com.android.p019e.C0217a;
import com.android.ui.BaseActivity;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p026c.C0474a;
import com.ghosun.dict.p027d.C0503i;
import com.ghosun.dict.p030e.C0525i;
import com.ghosun.dict.p031f.C0556am;
import com.ghosun.dict.p031f.C0559ap;
import com.ghosun.dict.p031f.C0571k;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

/* JADX INFO: loaded from: classes.dex */
public class MainWordDictActivity extends BaseActivity implements TextWatcher, View.OnClickListener, View.OnCreateContextMenuListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: b */
    public MyApplication f836b;

    /* JADX INFO: renamed from: c */
    public String f837c;

    /* JADX INFO: renamed from: d */
    MediaPlayer f838d = null;

    /* JADX INFO: renamed from: e */
    C0474a f839e;

    /* JADX INFO: renamed from: f */
    public int f840f;

    /* JADX INFO: renamed from: g */
    private Context f841g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f842h;

    /* JADX INFO: renamed from: i */
    private EditText f843i;

    /* JADX INFO: renamed from: j */
    private ImageView f844j;

    /* JADX INFO: renamed from: k */
    private Button f845k;

    /* JADX INFO: renamed from: l */
    private ListView f846l;

    /* JADX INFO: renamed from: m */
    private C0206a f847m;

    /* JADX INFO: renamed from: n */
    private int f848n;

    /* JADX INFO: renamed from: o */
    private int f849o;

    /* JADX INFO: renamed from: p */
    String f850p;

    /* JADX INFO: renamed from: c */
    private void m951c() {
        C0571k c0571kM1309c;
        String strTrim = this.f843i.getText().toString().toLowerCase().trim();
        if (C0204e.m666a(strTrim)) {
            this.f840f = 1;
            ArrayList arrayList = new ArrayList();
            this.f836b.m758b();
            C0503i.m1406a(1);
            List<C0559ap> list = this.f836b.m758b().f2067f;
            for (C0559ap c0559ap : list) {
                C0571k c0571k = new C0571k();
                c0571k.word = c0559ap.word.getBytes();
                arrayList.add(c0571k);
            }
            this.f847m.m676a((List) arrayList);
            if (list.size() > 0) {
                this.f847m.m687e(0);
                this.f846l.setSelection(0);
                return;
            }
            return;
        }
        this.f840f = 0;
        byte[] bytes = strTrim.getBytes();
        int iM1305b = this.f836b.m760d().m1333t() ? this.f836b.m760d().m1305b(bytes) : this.f836b.m760d().m1296a(bytes);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < 20 && (c0571kM1309c = this.f836b.m760d().m1309c(iM1305b + i)) != null; i++) {
            arrayList2.add(c0571kM1309c);
        }
        this.f848n = iM1305b;
        this.f849o = arrayList2.size();
        this.f837c = strTrim;
        this.f847m.m676a((List) arrayList2);
        if (arrayList2.size() > 0) {
            this.f847m.m687e(0);
            this.f846l.setSelection(0);
        }
    }

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString() == null || ConstantsUI.PREF_FILE_PATH.equals(editable.toString())) {
            this.f844j.setVisibility(4);
        } else {
            this.f844j.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: b */
    void m952b() {
        this.f843i.setFocusable(true);
        this.f843i.setFocusableInTouchMode(true);
        getWindow().setSoftInputMode(5);
        ((InputMethodManager) getSystemService("input_method")).showSoftInput(this.f843i, 1);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (compoundButton.getId()) {
            case R.id.checkBoxxszych /* 2131099863 */:
                if (z) {
                    this.f839e.f1918d.setChecked(false);
                    this.f836b.m760d().m1300a(z ? false : true);
                }
                this.f836b.m760d().m1311c(z);
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxxscz /* 2131099864 */:
                if (z) {
                    this.f839e.f1918d.setChecked(false);
                    this.f836b.m760d().m1300a(z ? false : true);
                }
                this.f836b.m760d().m1307b(z);
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxzxsksch /* 2131099866 */:
                if (z) {
                    this.f839e.f1916b.setChecked(false);
                    this.f836b.m760d().m1311c(!z);
                    this.f839e.f1917c.setChecked(false);
                    this.f836b.m760d().m1307b(z ? false : true);
                }
                this.f836b.m760d().m1300a(z);
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxgk /* 2131099868 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 512;
                } else {
                    this.f836b.m760d().f1948a &= 3583;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxsj /* 2131099870 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 16;
                } else {
                    this.f836b.m760d().f1948a &= 239;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxlj /* 2131099871 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 8;
                } else {
                    this.f836b.m760d().f1948a &= 247;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxzs /* 2131099872 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 4;
                } else {
                    this.f836b.m760d().f1948a &= 251;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxzb /* 2131099873 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 2;
                } else {
                    this.f836b.m760d().f1948a &= 253;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxky /* 2131099874 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 32;
                } else {
                    this.f836b.m760d().f1948a &= 223;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxys /* 2131099875 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 256;
                } else {
                    this.f836b.m760d().f1948a &= 3839;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxtf /* 2131099876 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 128;
                } else {
                    this.f836b.m760d().f1948a &= 127;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxgre /* 2131099877 */:
                if (z) {
                    this.f836b.m760d().f1948a |= 64;
                } else {
                    this.f836b.m760d().f1948a &= 191;
                }
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxnxjs /* 2131099879 */:
                this.f836b.m760d().m1334u();
                this.f836b.m760d().m1310c();
                m951c();
                break;
            case R.id.checkBoxxshy /* 2131099881 */:
                this.f836b.m760d().m1332s();
                this.f836b.m760d().m1310c();
                this.f847m.notifyDataSetChanged();
                break;
            case R.id.checkBoxeyes /* 2131099883 */:
                this.f836b.m759c().m1387c(MyApplication.f546b);
                this.f847m.notifyDataSetChanged();
                this.f846l.setBackgroundResource(this.f836b.m759c().m1380a());
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ButtonSearch /* 2131099907 */:
                if (this.f839e == null) {
                    this.f839e = new C0474a(this.f841g, this.f845k, this);
                }
                this.f839e.m1288a(this.f836b);
                ((InputMethodManager) this.f841g.getSystemService("input_method")).hideSoftInputFromWindow(this.f843i.getWindowToken(), 0);
                break;
            case R.id.ImageViewSearch /* 2131099908 */:
                this.f843i.setText(ConstantsUI.PREF_FILE_PATH);
                this.f844j.setVisibility(4);
                this.f843i.requestFocus();
                ((InputMethodManager) getSystemService("input_method")).showSoftInput(this.f843i, 0);
                break;
        }
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        String strSubstring;
        C0571k c0571k = (C0571k) this.f847m.getItem(((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).position);
        switch (menuItem.getItemId()) {
            case 0:
                C0559ap c0559ap = new C0559ap();
                c0559ap.word = new String(c0571k.word);
                if (c0571k.meaning != null) {
                    String str = new String(c0571k.meaning);
                    int iIndexOf = str.indexOf("<hr>");
                    strSubstring = iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
                } else {
                    strSubstring = ConstantsUI.PREF_FILE_PATH;
                }
                c0559ap.meaning = strSubstring;
                c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                if (this.f836b.m758b().f2064a == 0) {
                    c0559ap.group_id = this.f836b.m758b().f2065b == -1 ? 0 : this.f836b.m758b().f2065b;
                } else {
                    c0559ap.group_id = 0;
                }
                C0236m c0236m = new C0236m(this.f841g);
                if (c0236m.m862a(c0559ap.word) > 0) {
                    Toast.makeText(this.f841g, "单词已经存在", 0).show();
                } else {
                    c0236m.m861a(c0559ap);
                    this.f836b.m758b().f2066e.add(0, c0559ap);
                    Toast.makeText(this.f841g, "生词本已添加", 0).show();
                    int i = Integer.parseInt(this.f836b.m760d().m1303a(c0559ap.word)[2]);
                    C0235l c0235l = new C0235l(this.f841g);
                    if (c0235l.m834a(MyApplication.f617n.gu_id, i) <= 0) {
                        C0556am c0556am = new C0556am();
                        c0556am.user_id = MyApplication.f617n.gu_id;
                        c0556am.word_pos = i;
                        c0556am.remember_times = 0;
                        long jM660b = new C0201b().m660b();
                        c0556am.next_date = 0L;
                        c0556am.rem_date = jM660b;
                        c0556am.err_date = jM660b;
                        c0556am.wc_status = 2;
                        c0556am.t_count = 1;
                        c0556am.r_count = 0;
                        c0556am.e_count = 1;
                        c0556am.wc_word = c0559ap.word;
                        c0556am.wc_meaning = c0559ap.meaning;
                        c0235l.m839a(c0556am);
                    }
                }
                break;
            case 1:
                String str2 = new String(c0571k.word);
                String str3 = "http://hljios.10kbang.com:81/dictmp3/" + str2.substring(0, 1).toLowerCase() + FilePathGenerator.ANDROID_DIR_SEP + str2 + ".mp3";
                try {
                    this.f850p = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str3.getBytes());
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f850p = ConstantsUI.PREF_FILE_PATH;
                }
                if (C0204e.m666a(this.f850p)) {
                    Toast.makeText(getBaseContext(), "未知错误", 0).show();
                } else if (new File(this.f850p).exists()) {
                    if (this.f838d == null) {
                        this.f838d = new MediaPlayer();
                    } else {
                        this.f838d.reset();
                    }
                    try {
                        this.f838d.setDataSource(new FileInputStream(this.f850p).getFD());
                        this.f838d.prepare();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    this.f838d.start();
                } else if (!C0217a.m728a(this.f841g)) {
                    Toast.makeText(getBaseContext(), "无法连接到语音服务器.", 0).show();
                } else {
                    AsyncTaskC0268ay asyncTaskC0268ay = new AsyncTaskC0268ay(this, this.f841g, false);
                    asyncTaskC0268ay.f560d = false;
                    asyncTaskC0268ay.f561e = false;
                    asyncTaskC0268ay.f562f = true;
                    asyncTaskC0268ay.f567k = this.f850p;
                    asyncTaskC0268ay.f565i = str3;
                    asyncTaskC0268ay.m710a();
                }
                break;
            case 4:
                Intent intent = new Intent(this.f841g, (Class<?>) WordMeaning.class);
                intent.putExtra("wordId", c0571k.f0id);
                intent.putExtra("insertIntoDao", true);
                intent.putExtra("meaningType", 1);
                startActivity(intent);
                break;
        }
        return super.onContextItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f836b = (MyApplication) getApplicationContext();
        this.f841g = m745a();
        setContentView(R.layout.acitivity_titlebar_edt_img_btn_listview);
        this.f842h = (RelativeLayout) findViewById(R.id.LinearLayoutSearch);
        this.f843i = (EditText) findViewById(R.id.EditTextSearch);
        this.f843i.clearFocus();
        this.f844j = (ImageView) findViewById(R.id.ImageViewSearch);
        this.f845k = (Button) findViewById(R.id.ButtonSearch);
        this.f843i.addTextChangedListener(this);
        this.f844j.setOnClickListener(this);
        this.f845k.setOnClickListener(this);
        this.f846l = (ListView) findViewById(R.id.ListView1);
        this.f847m = new C0206a(this, this.f846l, C0525i.class);
        this.f846l.setChoiceMode(1);
        this.f847m.m688f(1);
        this.f846l.setAdapter((ListAdapter) this.f847m);
        this.f846l.setOnItemClickListener(this);
        this.f846l.setOnCreateContextMenuListener(this);
        this.f846l.setOnScrollListener(this);
        byte[] bArrM1314e = this.f836b.m760d().m1314e(this.f836b.m760d().m1330q());
        if (bArrM1314e != null) {
            String str = new String(bArrM1314e);
            this.f843i.setText(str);
            this.f843i.setSelection(str.length());
        }
        new Timer().schedule(new C0266aw(this), 500L);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int i = ((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position;
        C0571k c0571k = (C0571k) this.f847m.getItem(i);
        this.f847m.m687e(i);
        contextMenu.add(0, 0, 0, "加入生词本");
        if ((c0571k.level & 1) != 0) {
            contextMenu.add(0, 1, 0, "发音");
        }
        contextMenu.add(0, 4, 0, "查看");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (!this.f847m.m686d(i) && !this.f836b.m760d().m1331r()) {
            this.f847m.m687e(i);
            ((InputMethodManager) this.f841g.getSystemService("input_method")).hideSoftInputFromWindow(this.f843i.getWindowToken(), 0);
            return;
        }
        if (this.f840f != 0) {
            Intent intent = new Intent(this.f841g, (Class<?>) WordMeaning.class);
            intent.putExtra("insertIntoDao", false);
            intent.putExtra("wordId", i);
            intent.putExtra("meaningType", 4);
            startActivity(intent);
            return;
        }
        C0571k c0571k = (C0571k) this.f847m.getItem(i);
        this.f836b.m760d().m1320h(this.f836b.m760d().m1304b(c0571k.f0id));
        Intent intent2 = new Intent(this.f841g, (Class<?>) WordMeaning.class);
        intent2.putExtra("wordId", c0571k.f0id);
        intent2.putExtra("insertIntoDao", true);
        intent2.putExtra("meaningType", 1);
        startActivity(intent2);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (this.f839e == null) {
            this.f839e = new C0474a(this.f841g, this.f845k, this);
        }
        if (this.f839e.isShowing()) {
            this.f839e.dismiss();
            return false;
        }
        this.f839e.m1288a(this.f836b);
        return false;
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f846l.setBackgroundResource(this.f836b.m759c().m1380a());
        this.f846l.setDivider(getResources().getDrawable(this.f836b.m759c().m1386c()));
        this.f846l.setDividerHeight(1);
        this.f847m.notifyDataSetChanged();
        this.f842h.setBackgroundResource(this.f836b.m759c().f2039b);
        if (this.f836b.m759c().m1385b()) {
            this.f843i.setBackgroundResource(R.color.gray);
        } else {
            this.f843i.setBackgroundResource(R.color.white);
        }
        if (this.f840f == 0) {
            new Timer().schedule(new C0267ax(this), 500L);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (this.f840f != 1 && i == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            synchronized (this) {
                int i2 = this.f849o + this.f848n;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < 20; i3++) {
                    C0571k c0571kM1309c = this.f836b.m760d().m1309c(i2 + i3);
                    if (c0571kM1309c != null) {
                        arrayList.add(c0571kM1309c);
                    }
                }
                this.f849o += arrayList.size();
                this.f847m.m681b((List) arrayList);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m951c();
    }
}
