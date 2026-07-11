package com.ghosun.dict.activity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.ui.BaseActivity;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p031f.C0556am;
import com.ghosun.dict.p031f.C0575o;
import com.p013a.C0201b;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MainWordCardActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: b */
    public MyApplication f811b;

    /* JADX INFO: renamed from: c */
    Context f812c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f813d;

    /* JADX INFO: renamed from: e */
    private ScrollView f814e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f815f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f816g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f817h;

    /* JADX INFO: renamed from: i */
    private TextView f818i;

    /* JADX INFO: renamed from: j */
    private ImageButton f819j;

    /* JADX INFO: renamed from: k */
    private Button f820k;

    /* JADX INFO: renamed from: l */
    private TextView f821l;

    /* JADX INFO: renamed from: m */
    private TextView f822m;

    /* JADX INFO: renamed from: n */
    private Button f823n;

    /* JADX INFO: renamed from: o */
    Button f824o;

    /* JADX INFO: renamed from: p */
    private TextView f825p;

    /* JADX INFO: renamed from: q */
    private TextView f826q;

    /* JADX INFO: renamed from: r */
    private Button f827r;

    /* JADX INFO: renamed from: s */
    private Button f828s;

    /* JADX INFO: renamed from: t */
    private Button f829t;

    /* JADX INFO: renamed from: u */
    private Button f830u;

    /* JADX INFO: renamed from: v */
    private Button f831v;

    /* JADX INFO: renamed from: w */
    private Button f832w;

    /* JADX INFO: renamed from: x */
    private CheckBox f833x;

    /* JADX INFO: renamed from: y */
    private CheckBox f834y;

    /* JADX INFO: renamed from: z */
    private CheckBox f835z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String[] m946a(int i) {
        String strSubstring;
        String str;
        String strSubstring2;
        String str2;
        int iLastIndexOf;
        int iIndexOf;
        int iIndexOf2;
        String strTrim = new String(this.f811b.m760d().m1314e(i)).toLowerCase().trim();
        String str3 = new String(this.f811b.m760d().m1316f(i));
        int iIndexOf3 = str3.indexOf("<hr>");
        if (iIndexOf3 > 0) {
            str3 = str3.substring(0, iIndexOf3);
        }
        if (!str3.startsWith("英[") || (iIndexOf2 = str3.indexOf("]") + 1) <= 0) {
            strSubstring = str3;
            str = ConstantsUI.PREF_FILE_PATH;
        } else {
            String strSubstring3 = str3.substring(0, iIndexOf2);
            strSubstring = str3.substring(iIndexOf2);
            str = strSubstring3;
        }
        if (!strSubstring.startsWith("美[") || (iIndexOf = strSubstring.indexOf("]") + 1) <= 0) {
            strSubstring2 = strSubstring;
            str2 = ConstantsUI.PREF_FILE_PATH;
        } else {
            String strSubstring4 = strSubstring.substring(0, iIndexOf);
            strSubstring2 = strSubstring.substring(iIndexOf);
            str2 = strSubstring4;
        }
        if (strSubstring2.endsWith("】") && (iLastIndexOf = strSubstring2.lastIndexOf("【")) > 0) {
            strSubstring2 = strSubstring2.substring(0, iLastIndexOf);
        }
        int length = strSubstring2.length() - 1;
        if (strSubstring2.lastIndexOf(SpecilApiUtil.LINE_SEP) == length) {
            strSubstring2 = strSubstring2.substring(0, length);
        }
        return new String[]{strTrim, String.valueOf(str) + str2, strSubstring2};
    }

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    /* JADX INFO: renamed from: b */
    public void m949b() {
        this.f815f.setBackgroundResource(this.f811b.m759c().m1380a());
        this.f816g.setBackgroundResource(this.f811b.m759c().m1380a());
        this.f814e.setBackgroundResource(this.f811b.m759c().m1380a());
        this.f813d.setBackgroundResource(this.f811b.m759c().m1380a());
        this.f817h.setBackgroundResource(this.f811b.m759c().f2039b);
        this.f823n.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f824o.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f827r.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f828s.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f829t.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f831v.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f830u.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f832w.setBackgroundResource(this.f811b.m759c().f2041d);
        if (this.f811b.m759c().m1385b()) {
            this.f821l.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f822m.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f825p.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f826q.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f833x.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f835z.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f834y.setTextColor(getResources().getColor(R.color.listtextcolor));
        } else {
            this.f821l.setTextColor(-16777216);
            this.f822m.setTextColor(-16777216);
            this.f825p.setTextColor(-16777216);
            this.f826q.setTextColor(-16777216);
            this.f833x.setTextColor(-16777216);
            this.f835z.setTextColor(-16777216);
            this.f834y.setTextColor(-16777216);
        }
        C0235l c0235l = new C0235l(this.f812c);
        String string = MyApplication.f546b.getString("WordCardLibChoose_Name", "未选择");
        int iM849d = c0235l.m849d(MyApplication.f617n.gu_id);
        int i = MyApplication.f546b.getInt("word_count_choose_now", 20);
        C0201b c0201b = new C0201b();
        if (iM849d <= 0) {
            this.f827r.setClickable(false);
            Toast.makeText(this.f812c, "请选择词库", 0).show();
        } else {
            this.f827r.setClickable(true);
        }
        this.f824o.setText(String.valueOf(i) + "个/天");
        System.out.println("delete the effect of dict id");
        c0235l.m700a(new C0260aq(this));
        String string2 = MyApplication.f546b.getString("update_wordcard", ConstantsUI.PREF_FILE_PATH);
        String strM658a = c0201b.m658a("yyyyMMdd");
        if (c0235l.m851e(MyApplication.f617n.gu_id) <= 0 && !C0204e.m665a(strM658a, string2)) {
            int i2 = MyApplication.f546b.getInt("word_card_order", 1);
            if (i2 == 3) {
                HashMap map = new HashMap();
                for (C0556am c0556am : (Iterable<C0556am>) (Object) c0235l.m850d(MyApplication.f617n.gu_id, 5)) {
                    boolean z = false;
                    byte[] bArrM1314e = this.f811b.m760d().m1314e(c0556am.word_pos);
                    if (bArrM1314e != null) {
                        int iM1354a = this.f811b.m761e().m1354a(new String(bArrM1314e).toLowerCase());
                        if (iM1354a != -1) {
                            this.f811b.m761e().m1357a(iM1354a);
                            int i3 = 0;
                            while (true) {
                                int i4 = i3;
                                if (i4 >= C0495b.f1997q.size()) {
                                    break;
                                }
                                C0575o c0575o = (C0575o) C0495b.f1997q.get(i4);
                                if (c0575o.getType() != 1 && c0575o.getType() != 3) {
                                    List arrayList = (List) map.get(Integer.valueOf(c0575o.getEtymaId()));
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map.put(Integer.valueOf(c0575o.getEtymaId()), arrayList);
                                    }
                                    arrayList.add(c0556am);
                                    z = true;
                                }
                                i3 = i4 + 1;
                            }
                        }
                        if (!z) {
                            List arrayList2 = (List) map.get(-1);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                map.put(-1, arrayList2);
                            }
                            arrayList2.add(c0556am);
                        }
                    }
                }
                ArrayList<Map.Entry> arrayList3 = new ArrayList(map.entrySet());
                Collections.sort(arrayList3, new C0261ar(this));
                ArrayList<C0556am> arrayList4 = new ArrayList();
                int i5 = 0;
                for (Map.Entry entry : arrayList3) {
                    if (((Integer) entry.getKey()).intValue() != -1) {
                        List list = (List) entry.getValue();
                        if (i5 > i) {
                            break;
                        }
                        Iterator it = list.iterator();
                        int i6 = i5;
                        while (it.hasNext()) {
                            arrayList4.add((C0556am) it.next());
                            i6++;
                        }
                        i5 = i6;
                    }
                }
                List<C0556am> list2 = (List) map.get(-1);
                if (list2 != null) {
                    for (C0556am c0556am2 : list2) {
                        if (i5 < i) {
                            arrayList4.add(c0556am2);
                            i5++;
                        }
                        if (i5 > i) {
                            break;
                        }
                    }
                }
                if (arrayList4.size() > 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    for (C0556am c0556am3 : arrayList4) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(",");
                        }
                        stringBuffer.append(c0556am3.wc_id);
                    }
                    c0235l.m838a(MyApplication.f617n.gu_id, stringBuffer.toString());
                    MyApplication.f546b.edit().putString("update_wordcard", strM658a).commit();
                }
            } else {
                c0235l.m837a(MyApplication.f617n.gu_id, i, i2);
                MyApplication.f546b.edit().putString("update_wordcard", strM658a).commit();
            }
        }
        this.f821l.setText("词库:");
        this.f821l.append(string);
        int iM852f = c0235l.m852f(MyApplication.f617n.gu_id);
        if (iM852f >= iM849d) {
            Toast.makeText(this.f812c, "已经背完所有单词了，快去添加新词库吧", 0).show();
        }
        this.f822m.setText("单词量:");
        this.f822m.append(String.valueOf(iM852f));
        this.f822m.append(FilePathGenerator.ANDROID_DIR_SEP);
        this.f822m.append(String.valueOf(iM849d));
        this.f822m.append("个");
        int iM851e = c0235l.m851e(MyApplication.f617n.gu_id);
        this.f825p.setText("今日需新学单词:");
        this.f825p.append(String.valueOf(iM851e));
        this.f825p.append("个");
        int i7 = 0 + iM851e;
        int iM835a = c0235l.m835a(MyApplication.f617n.gu_id, c0201b.m660b());
        this.f826q.setText("今日需复习单词:");
        this.f826q.append(String.valueOf(iM835a));
        this.f826q.append("个");
        int i8 = i7 + iM835a;
        this.f827r.setText("开始背单词");
        this.f827r.append("(");
        this.f827r.append(String.valueOf(i8));
        this.f827r.append(")");
        if (i8 > 0 || iM849d <= 0) {
            return;
        }
        this.f827r.setText("加量背10个单词");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                startActivity(new Intent(this.f812c, (Class<?>) WordCardLibChooseActivity.class));
                break;
            case R.id.button2 /* 2131099741 */:
                int i = MyApplication.f546b.getInt("word_count_choose_now", 0);
                int[] iArr = {20, 50, 100, 150, 200, 500};
                int i2 = 0;
                while (i2 < iArr.length) {
                    if (i == iArr[i2]) {
                        String[] strArr = {"20个/天", "50个/天", "100个/天", "150个/天", "200个/天", "500个/天"};
                        AlertDialog.Builder builder = new AlertDialog.Builder(this.f812c);
                        builder.setCancelable(true);
                        builder.setTitle("选择单词数量");
                        builder.setSingleChoiceItems(strArr, i2, new DialogInterfaceOnClickListenerC0262as(this, iArr, strArr));
                        builder.setNegativeButton("取消", (DialogInterface.OnClickListener) null);
                        builder.show();
                    } else {
                        i2++;
                    }
                    break;
                }
                i2 = 0;
                String[] strArr2 = {"20个/天", "50个/天", "100个/天", "150个/天", "200个/天", "500个/天"};
                AlertDialog.Builder builder2 = new AlertDialog.Builder(this.f812c);
                builder2.setCancelable(true);
                builder2.setTitle("选择单词数量");
                builder2.setSingleChoiceItems(strArr2, i2, new DialogInterfaceOnClickListenerC0262as(this, iArr, strArr2));
                builder2.setNegativeButton("取消", (DialogInterface.OnClickListener) null);
                builder2.show();
                break;
            case R.id.button3 /* 2131099743 */:
                if (MyApplication.f617n.gu_id > 0) {
                    C0235l c0235l = new C0235l(this.f812c);
                    if (c0235l.m845c(MyApplication.f617n.gu_id, new C0201b().m660b()) <= 0) {
                        c0235l.m837a(MyApplication.f617n.gu_id, 10, MyApplication.f546b.getInt("word_card_order", 1));
                    }
                    if (c0235l.m845c(MyApplication.f617n.gu_id, new C0201b().m660b()) > 0) {
                        startActivity(new Intent(this.f812c, (Class<?>) WordCardRememberActivity.class));
                    } else {
                        Toast.makeText(this.f812c, "已经背完所有单词了，快去添加新词库吧", 0).show();
                    }
                } else {
                    startActivity(new Intent(this.f812c, (Class<?>) LoginActivity.class));
                }
                break;
            case R.id.cbRoot /* 2131099758 */:
                if (MyApplication.f546b.getInt("word_card_order", 1) != 3) {
                    new AlertDialog.Builder(this.f812c).setCancelable(true).setTitle("重新生成今日任务么?").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0265av(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                }
                MyApplication.f546b.edit().putInt("word_card_order", 3).commit();
                this.f835z.setChecked(false);
                this.f834y.setChecked(false);
                this.f833x.setChecked(true);
                break;
            case R.id.cbOrder /* 2131099759 */:
                if (MyApplication.f546b.getInt("word_card_order", 1) != 2) {
                    new AlertDialog.Builder(this.f812c).setCancelable(true).setTitle("重新生成今日任务么?").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0263at(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                }
                MyApplication.f546b.edit().putInt("word_card_order", 2).commit();
                this.f835z.setChecked(false);
                this.f834y.setChecked(true);
                this.f833x.setChecked(false);
                break;
            case R.id.cbRandom /* 2131099760 */:
                if (MyApplication.f546b.getInt("word_card_order", 1) != 1) {
                    new AlertDialog.Builder(this.f812c).setCancelable(true).setTitle("重新生成今日任务么?").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0264au(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                }
                MyApplication.f546b.edit().putInt("word_card_order", 1).commit();
                this.f834y.setChecked(false);
                this.f833x.setChecked(false);
                this.f835z.setChecked(true);
                break;
            case R.id.button6 /* 2131099761 */:
                startActivity(new Intent(this.f812c, (Class<?>) WordCardMoreActivity.class));
                break;
            case R.id.btWordList /* 2131099762 */:
                startActivity(new Intent(this.f812c, (Class<?>) WordCardWordListActivity.class));
                break;
            case R.id.button9 /* 2131099763 */:
                startActivity(new Intent(this.f812c, (Class<?>) WordCardExamLibActivity.class));
                break;
            case R.id.button8 /* 2131099764 */:
                startActivity(new Intent(this.f812c, (Class<?>) WordCardJiaoCaiActivity.class));
                break;
            case R.id.button7 /* 2131099765 */:
                Intent intent = new Intent(this.f812c, (Class<?>) Browser.class);
                intent.putExtra("url", "file:///android_asset/howtolearn.html");
                intent.putExtra("title", "怎样背单词");
                intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
                startActivity(intent);
                break;
            case R.id.buttonLogin /* 2131099837 */:
                startActivity(new Intent(this.f812c, (Class<?>) LoginActivity.class));
                break;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f811b = (MyApplication) getApplicationContext();
        this.f812c = m745a();
        setContentView(R.layout.activity_wordcard);
        this.f813d = (LinearLayout) findViewById(R.id.background);
        this.f814e = (ScrollView) findViewById(R.id.scrollView);
        this.f815f = (LinearLayout) findViewById(R.id.bkView1);
        this.f816g = (LinearLayout) findViewById(R.id.bkView2);
        this.f817h = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f818i = (TextView) findViewById(R.id.titlebar_center);
        this.f818i.setText("背单词");
        this.f818i.setVisibility(0);
        this.f819j = (ImageButton) findViewById(R.id.titlebar_left);
        this.f819j.setVisibility(4);
        this.f820k = (Button) findViewById(R.id.titlebar_right);
        this.f820k.setBackgroundResource(this.f811b.m759c().f2041d);
        this.f820k.setText(ConstantsUI.PREF_FILE_PATH);
        this.f820k.setVisibility(8);
        this.f821l = (TextView) findViewById(R.id.textView1);
        this.f822m = (TextView) findViewById(R.id.textView2);
        this.f823n = (Button) findViewById(R.id.button1);
        this.f823n.setOnClickListener(this);
        this.f824o = (Button) findViewById(R.id.button2);
        this.f824o.setOnClickListener(this);
        this.f825p = (TextView) findViewById(R.id.textView3);
        this.f826q = (TextView) findViewById(R.id.textView4);
        this.f827r = (Button) findViewById(R.id.button3);
        this.f827r.setOnClickListener(this);
        this.f828s = (Button) findViewById(R.id.button6);
        this.f828s.setOnClickListener(this);
        this.f831v = (Button) findViewById(R.id.button9);
        this.f831v.setOnClickListener(this);
        this.f829t = (Button) findViewById(R.id.button8);
        this.f829t.setOnClickListener(this);
        this.f830u = (Button) findViewById(R.id.button7);
        this.f830u.setOnClickListener(this);
        this.f832w = (Button) findViewById(R.id.btWordList);
        this.f832w.setOnClickListener(this);
        this.f833x = (CheckBox) findViewById(R.id.cbRoot);
        this.f833x.setOnClickListener(this);
        this.f834y = (CheckBox) findViewById(R.id.cbOrder);
        this.f834y.setOnClickListener(this);
        this.f835z = (CheckBox) findViewById(R.id.cbRandom);
        this.f835z.setOnClickListener(this);
        int i = MyApplication.f546b.getInt("word_card_order", 1);
        if (i == 1) {
            this.f835z.setChecked(true);
        } else {
            this.f835z.setChecked(false);
        }
        if (i == 2) {
            this.f834y.setChecked(true);
        } else {
            this.f834y.setChecked(false);
        }
        if (i == 3) {
            this.f833x.setChecked(true);
        } else {
            this.f833x.setChecked(false);
        }
        int i2 = MyApplication.f546b.getInt("WordCardLibChoose", 0);
        if (i2 > 0) {
            int[] iArr = {this.f811b.m760d().f1963p, this.f811b.m760d().f1964q, this.f811b.m760d().f1965r, this.f811b.m760d().f1966s, this.f811b.m760d().f1967t, this.f811b.m760d().f1968u, this.f811b.m760d().f1969v, this.f811b.m760d().f1971x, this.f811b.m760d().f1970w, 0};
            MyApplication.f546b.edit().putString("WordCardLibChoose_Name", new String[]{"大学英语四级", "大学英语六级", "专业四级", "专业八级", "研究生英语入学考试", "托福", "GRE", "高考", "雅思", "未选择"}[i2 - 1]).remove("WordCardLibChoose").commit();
        }
        int i3 = MyApplication.f546b.getInt("word_count_choose", -1);
        if (i3 >= 10 || i3 <= -1) {
            return;
        }
        MyApplication.f546b.edit().putInt("word_count_choose_now", new int[]{20, 50, 100, 150, 200, 500}[i3]).remove("word_count_choose").commit();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.clear();
        return false;
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m949b();
    }
}
