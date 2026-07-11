package com.ghosun.dict.activity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p014a.C0206a;
import com.android.ui.BaseActivity;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0224a;
import com.ghosun.dict.p023a.C0226c;
import com.ghosun.dict.p023a.C0228e;
import com.ghosun.dict.p023a.C0234k;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p027d.C0503i;
import com.ghosun.dict.p030e.C0524h;
import com.ghosun.dict.p031f.C0559ap;
import com.ghosun.dict.p031f.C0565e;
import com.ghosun.dict.p031f.C0580t;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MainWordBookActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public MyApplication f799b;

    /* JADX INFO: renamed from: d */
    Context f801d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f802e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f803f;

    /* JADX INFO: renamed from: g */
    private TextView f804g;

    /* JADX INFO: renamed from: h */
    private ImageButton f805h;

    /* JADX INFO: renamed from: i */
    private ImageButton f806i;

    /* JADX INFO: renamed from: j */
    private ImageButton f807j;

    /* JADX INFO: renamed from: k */
    private ListView f808k;

    /* JADX INFO: renamed from: l */
    C0206a f809l;

    /* JADX INFO: renamed from: c */
    public int f800c = -1;

    /* JADX INFO: renamed from: m */
    private int f810m = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m938c() {
        int size = this.f799b.m758b().f2066e.size();
        for (int i = 0; i < size; i++) {
            C0559ap c0559ap = (C0559ap) this.f799b.m758b().f2066e.get(i);
            if (this.f799b.m758b().f2065b == -1) {
                this.f809l.m674a(c0559ap);
            } else if (this.f799b.m758b().f2065b == c0559ap.group_id) {
                this.f809l.m674a(c0559ap);
            }
        }
        if (this.f799b.m758b().f2065b == -1) {
            this.f804g.setText("生词本-全部 [ " + this.f809l.getCount() + " ] >");
        } else if (this.f799b.m758b().f2065b == 0) {
            this.f804g.setText("生词本-系统 [ " + this.f809l.getCount() + " ] >");
        } else {
            C0580t c0580t = (C0580t) new C0228e(this.f801d).m803b(this.f799b.m758b().f2065b);
            if (c0580t != null) {
                this.f804g.setText("生词本-" + c0580t.name + " [ " + this.f809l.getCount() + " ] >");
            }
        }
        this.f809l.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m941d() {
        if (MyApplication.f617n.gu_id <= 0) {
            startActivity(new Intent(this.f801d, (Class<?>) LoginActivity.class));
            return;
        }
        HashMap map = new HashMap();
        int size = this.f799b.m758b().f2066e.size();
        for (int i = 0; i < size; i++) {
            C0559ap c0559ap = (C0559ap) this.f799b.m758b().f2066e.get(i);
            List arrayList = (List) map.get(Integer.valueOf(c0559ap.group_id));
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(Integer.valueOf(c0559ap.group_id), arrayList);
            }
            arrayList.add(c0559ap.word);
        }
        HashMap map2 = new HashMap();
        List listM801a = new C0228e(this.f801d).m801a();
        int size2 = listM801a.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C0580t c0580t = (C0580t) listM801a.get(i2);
            map2.put(Integer.valueOf(c0580t.f2251id), c0580t.name);
        }
        map2.put(0, "系统生词");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = new JSONObject();
                int iIntValue = ((Integer) it.next()).intValue();
                List list = (List) map.get(Integer.valueOf(iIntValue));
                if (list != null) {
                    jSONObject2.m1612a("wb_type_type", iIntValue == 0 ? 0 : 1);
                    jSONObject2.m1613a("wb_type_name", map2.get(Integer.valueOf(iIntValue)));
                    StringBuffer stringBuffer = new StringBuffer();
                    int size3 = list.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        stringBuffer.append(",");
                        stringBuffer.append((String) list.get(i3));
                    }
                    if (stringBuffer.length() > 0) {
                        jSONObject2.m1613a("wb_words", stringBuffer.substring(1).toString());
                    } else {
                        jSONObject2.m1613a("wb_words", ConstantsUI.PREF_FILE_PATH);
                    }
                    jSONArray.m1602a(jSONObject2);
                }
            }
            jSONObject.m1613a("types", jSONArray);
            AsyncTaskC0258ao asyncTaskC0258ao = new AsyncTaskC0258ao(this, this.f801d, false);
            asyncTaskC0258ao.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
            asyncTaskC0258ao.m708a("datas", jSONObject.toString());
            asyncTaskC0258ao.f565i = "http://dict.dicts.cn/dict/service/Dict/UpLoadUserWords.svc";
            asyncTaskC0258ao.m710a();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this.f801d, "备份失败!", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m942e() {
        if (MyApplication.f617n.gu_id <= 0) {
            startActivity(new Intent(this.f801d, (Class<?>) LoginActivity.class));
            return;
        }
        AsyncTaskC0259ap asyncTaskC0259ap = new AsyncTaskC0259ap(this, this.f801d, false);
        asyncTaskC0259ap.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0259ap.f565i = "http://dict.dicts.cn/dict/service/Dict/DownLoadUserWords.svc";
        asyncTaskC0259ap.m710a();
    }

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    /* JADX INFO: renamed from: b */
    public void m944b() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f801d);
        builder.setCancelable(true);
        builder.setTitle("操作");
        builder.setItems(new String[]{"导入/导出", "备份（覆盖服务器）", "恢复（覆盖本地）", "更多...", "取消"}, new DialogInterfaceOnClickListenerC0255al(this));
        builder.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.TextView1 /* 2131099750 */:
                startActivity(new Intent(this.f801d, (Class<?>) RememberActivity.class));
                break;
            case R.id.ImageButton1 /* 2131099801 */:
                m944b();
                break;
            case R.id.titlebar_center /* 2131099805 */:
                startActivity(new Intent(this.f801d, (Class<?>) WordBookGroupActivity.class));
                break;
            case R.id.titlebar_left /* 2131099806 */:
                if (this.f810m == 1) {
                    this.f809l.m685d();
                }
                this.f810m++;
                if (this.f810m > 2) {
                    this.f810m = 0;
                }
                if (this.f810m <= 0) {
                    this.f809l.m688f(0);
                    this.f808k.setChoiceMode(0);
                    this.f806i.setVisibility(8);
                    this.f809l.m682c();
                } else if (this.f810m == 1) {
                    this.f809l.m688f(2);
                    this.f808k.setChoiceMode(2);
                    this.f809l.m682c();
                } else {
                    this.f806i.setVisibility(0);
                }
                break;
            case R.id.titlebar_right /* 2131099909 */:
                Iterator it = this.f809l.f537f.keySet().iterator();
                ArrayList<C0559ap> arrayList = new ArrayList();
                while (it.hasNext()) {
                    arrayList.add((C0559ap) this.f809l.getItem(((Integer) it.next()).intValue()));
                }
                for (C0559ap c0559ap : arrayList) {
                    if (this.f799b.m758b().f2064a == 0) {
                        new C0236m(this.f801d).m870c(c0559ap.f0id);
                        this.f799b.m758b().f2066e.remove(c0559ap);
                        this.f809l.m684c(c0559ap);
                        if (this.f799b.m758b().f2065b == -1) {
                            this.f804g.setText("生词本-全部 [ " + this.f809l.getCount() + " ] >");
                        } else if (this.f799b.m758b().f2065b == 0) {
                            this.f804g.setText("生词本-系统 [ " + this.f809l.getCount() + " ] >");
                        } else {
                            C0580t c0580t = (C0580t) new C0228e(this.f801d).m803b(this.f799b.m758b().f2065b);
                            if (c0580t != null) {
                                this.f804g.setText("生词本-" + c0580t.name + " [ " + this.f809l.getCount() + " ] >");
                            }
                        }
                    } else if (this.f799b.m758b().f2064a == 1) {
                        new C0234k(this.f801d).m830b(c0559ap.f0id);
                        this.f799b.m758b().f2067f.remove(c0559ap);
                        this.f809l.m684c(c0559ap);
                        this.f804g.setText("查询历史 [ " + this.f809l.getCount() + " ] >");
                    } else {
                        new C0226c(this.f801d).m794b(c0559ap.f0id);
                        new C0224a(this.f801d).m783a(-1, c0559ap.group_id);
                        this.f809l.m684c(c0559ap);
                        this.f804g.setText("阅读 [ " + this.f809l.getCount() + " ] >");
                    }
                }
                this.f810m = 0;
                if (this.f810m > 0) {
                    this.f809l.m688f(2);
                    this.f808k.setChoiceMode(2);
                } else {
                    this.f809l.m688f(0);
                    this.f808k.setChoiceMode(0);
                    this.f806i.setVisibility(8);
                }
                this.f809l.m682c();
                this.f809l.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f799b = (MyApplication) getApplicationContext();
        this.f801d = m745a();
        setContentView(R.layout.acitivity_wordbook);
        this.f802e = (LinearLayout) findViewById(R.id.background);
        this.f802e.setBackgroundResource(this.f799b.m759c().m1380a());
        this.f803f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f803f.setBackgroundResource(this.f799b.m759c().f2039b);
        this.f804g = (TextView) findViewById(R.id.titlebar_center);
        this.f804g.setOnClickListener(this);
        this.f805h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f805h.setOnClickListener(this);
        this.f806i = (ImageButton) findViewById(R.id.titlebar_right);
        this.f806i.setOnClickListener(this);
        this.f807j = (ImageButton) findViewById(R.id.ImageButton1);
        this.f807j.setOnClickListener(this);
        this.f808k = (ListView) findViewById(R.id.ListView1);
        this.f809l = new C0206a(this, this.f808k, C0524h.class);
        this.f808k.setAdapter((ListAdapter) this.f809l);
        this.f808k.setChoiceMode(0);
        this.f809l.m688f(0);
        this.f808k.setDivider(getResources().getDrawable(this.f799b.m759c().f2039b));
        this.f808k.setDividerHeight(1);
        this.f808k.setOnItemClickListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (this.f809l.f536e != 0) {
            if (2 == this.f809l.f536e) {
                this.f809l.m687e(i);
                if (this.f809l.f537f == null || this.f809l.f537f.size() <= 0) {
                    this.f806i.setVisibility(8);
                    return;
                } else {
                    this.f806i.setVisibility(0);
                    return;
                }
            }
            return;
        }
        if (this.f800c != i && !C0503i.f2063d) {
            this.f800c = i;
            this.f809l.notifyDataSetChanged();
            return;
        }
        this.f800c = i;
        Intent intent = new Intent(this.f801d, (Class<?>) WordMeaning.class);
        intent.putExtra("insertIntoDao", false);
        if (this.f799b.m758b().f2064a == 0) {
            intent.putExtra("wordId", this.f799b.m758b().f2066e.indexOf(this.f809l.getItem(i)));
            intent.putExtra("meaningType", 3);
        } else if (this.f799b.m758b().f2064a == 1) {
            intent.putExtra("wordId", this.f799b.m758b().f2067f.indexOf(this.f809l.getItem(i)));
            intent.putExtra("meaningType", 4);
        } else {
            try {
                intent.putExtra("wordId", ((C0559ap) this.f809l.getItem(i)).dict_pos);
                intent.putExtra("meaningType", 5);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        startActivity(intent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case 1:
                C0503i.m1408f();
                if (C0503i.m1407e() == 1) {
                    this.f799b.m758b().m1415d();
                } else if (C0503i.m1407e() == 2) {
                    this.f799b.m758b().m1414c();
                } else {
                    this.f799b.m758b().m1413b();
                }
                this.f809l.m672a();
                int size = this.f799b.m758b().f2066e.size();
                for (int i = 0; i < size; i++) {
                    C0559ap c0559ap = (C0559ap) this.f799b.m758b().f2066e.get(i);
                    if (this.f799b.m758b().f2065b == -1) {
                        this.f809l.m674a(c0559ap);
                    } else if (this.f799b.m758b().f2065b == c0559ap.group_id) {
                        this.f809l.m674a(c0559ap);
                    }
                }
                this.f809l.notifyDataSetChanged();
                return true;
            case 2:
                C0503i.m1409g();
                this.f809l.notifyDataSetChanged();
                return true;
            case 3:
            case 4:
            default:
                return true;
            case 5:
                m944b();
                return true;
        }
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f810m > 0) {
            this.f810m = 0;
            this.f809l.m688f(0);
            this.f808k.setChoiceMode(0);
            this.f806i.setVisibility(8);
            this.f809l.m682c();
            this.f809l.notifyDataSetChanged();
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        String str;
        menu.clear();
        if (C0503i.m1407e() == 1) {
            str = "字母排序";
        } else {
            str = C0503i.m1407e() == 2 ? "随机排序" : "时间排序";
        }
        if (this.f799b.m758b().f2064a == 0) {
            menu.add(0, 1, 0, str);
        }
        menu.add(0, 2, 0, C0503i.f2063d ? "隐藏含义" : "显示含义");
        return true;
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        int iIndexOf;
        super.onResume();
        this.f802e.setBackgroundResource(this.f799b.m759c().m1380a());
        this.f803f.setBackgroundResource(this.f799b.m759c().f2039b);
        this.f808k.setBackgroundResource(this.f799b.m759c().m1380a());
        this.f808k.setDivider(getResources().getDrawable(this.f799b.m759c().m1386c()));
        this.f808k.setDividerHeight(1);
        this.f809l.notifyDataSetChanged();
        this.f810m = 0;
        this.f809l.m688f(0);
        this.f808k.setChoiceMode(0);
        this.f806i.setVisibility(8);
        this.f809l.m682c();
        this.f809l.m672a();
        if (this.f799b.m758b().f2064a == 0) {
            m938c();
        } else if (this.f799b.m758b().f2064a == 1) {
            this.f809l.m676a(this.f799b.m758b().f2067f);
            this.f804g.setText("查询历史 [ " + this.f809l.getCount() + " ] >");
        } else {
            List listM795c = new C0226c(this.f801d).m795c(this.f799b.m758b().f2065b);
            int size = listM795c.size();
            for (int i = 0; i < size; i++) {
                C0565e c0565e = (C0565e) listM795c.get(i);
                byte[] bArrM1316f = this.f799b.m760d().m1316f(c0565e.dict_pos);
                String str = ConstantsUI.PREF_FILE_PATH;
                if (bArrM1316f != null && (iIndexOf = (str = new String(bArrM1316f)).indexOf("<hr>")) > 0) {
                    str = str.substring(0, iIndexOf);
                }
                C0559ap c0559ap = new C0559ap();
                c0559ap.f0id = c0565e.f0id;
                c0559ap.word = c0565e.word;
                c0559ap.group_id = c0565e.bookId;
                c0559ap.dict_pos = c0565e.dict_pos;
                c0559ap.meaning = str;
                this.f809l.m674a(c0559ap);
            }
            this.f804g.setText("阅读 [ " + this.f809l.getCount() + " ] >");
        }
        this.f809l.notifyDataSetChanged();
    }
}
