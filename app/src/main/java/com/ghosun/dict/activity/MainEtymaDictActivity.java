package com.ghosun.dict.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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
import com.android.p014a.C0206a;
import com.android.ui.BaseActivity;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p026c.C0475b;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p030e.C0523g;
import com.ghosun.dict.p031f.C0575o;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MainEtymaDictActivity extends BaseActivity implements TextWatcher, View.OnClickListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: b */
    public MyApplication f773b;

    /* JADX INFO: renamed from: c */
    ListView f774c;

    /* JADX INFO: renamed from: d */
    public String f775d;

    /* JADX INFO: renamed from: e */
    C0475b f776e;

    /* JADX INFO: renamed from: f */
    private Context f777f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f778g;

    /* JADX INFO: renamed from: h */
    private EditText f779h;

    /* JADX INFO: renamed from: i */
    private ImageView f780i;

    /* JADX INFO: renamed from: j */
    private Button f781j;

    /* JADX INFO: renamed from: k */
    private C0206a f782k;

    /* JADX INFO: renamed from: l */
    private int f783l;

    /* JADX INFO: renamed from: m */
    private int f784m;

    /* JADX INFO: renamed from: b */
    private void m923b() {
        String strTrim = this.f779h.getText().toString().toLowerCase().trim();
        if (strTrim == null || ConstantsUI.PREF_FILE_PATH.equals(strTrim)) {
            return;
        }
        C0495b c0495bM761e = this.f773b.m761e();
        int iM1359b = c0495bM761e.m1359b(strTrim.getBytes(), 0, c0495bM761e.f2006i);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 20 && iM1359b + i < c0495bM761e.f2006i; i++) {
            arrayList.add(c0495bM761e.m1362c(iM1359b + i));
        }
        this.f783l = iM1359b;
        this.f784m = arrayList.size();
        this.f775d = strTrim;
        this.f782k.m676a((List) arrayList);
        if (arrayList.size() > 0) {
            this.f782k.m687e(0);
            this.f774c.setSelection(0);
        }
    }

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString() == null || ConstantsUI.PREF_FILE_PATH.equals(editable.toString())) {
            this.f781j.setClickable(false);
            this.f780i.setVisibility(4);
        } else {
            this.f781j.setClickable(true);
            this.f780i.setVisibility(0);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (compoundButton.getId()) {
            case R.id.checkBoxHidePrefix /* 2131099884 */:
                break;
            case R.id.checkBoxHideMeaning /* 2131099885 */:
                this.f773b.m761e().m1370g();
                this.f782k.notifyDataSetChanged();
                break;
            default:
                return;
        }
        C0495b c0495bM761e = this.f773b.m761e();
        c0495bM761e.m1367e();
        c0495bM761e.m1360b();
        m923b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.TextViewFreq /* 2131099886 */:
                startActivity(new Intent(this.f777f, (Class<?>) EtymaFreqActivity.class));
                break;
            case R.id.ButtonSearch /* 2131099907 */:
                if (this.f776e == null) {
                    this.f776e = new C0475b(this.f777f, this.f781j, this, this);
                }
                this.f776e.m1290a(this.f773b);
                break;
            case R.id.ImageViewSearch /* 2131099908 */:
                this.f779h.setText(ConstantsUI.PREF_FILE_PATH);
                this.f780i.setVisibility(4);
                this.f779h.requestFocus();
                ((InputMethodManager) getSystemService("input_method")).showSoftInput(this.f779h, 0);
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f773b = (MyApplication) getApplicationContext();
        this.f777f = m745a();
        setContentView(R.layout.acitivity_titlebar_edt_img_btn_listview);
        this.f778g = (RelativeLayout) findViewById(R.id.LinearLayoutSearch);
        this.f779h = (EditText) findViewById(R.id.EditTextSearch);
        this.f779h.clearFocus();
        this.f780i = (ImageView) findViewById(R.id.ImageViewSearch);
        this.f781j = (Button) findViewById(R.id.ButtonSearch);
        this.f779h.addTextChangedListener(this);
        this.f780i.setOnClickListener(this);
        this.f781j.setOnClickListener(this);
        this.f774c = (ListView) findViewById(R.id.ListView1);
        this.f782k = new C0206a(this, this.f774c, C0523g.class);
        this.f774c.setChoiceMode(1);
        this.f782k.m688f(1);
        this.f774c.setAdapter((ListAdapter) this.f782k);
        this.f774c.setOnItemClickListener(this);
        C0575o c0575oM1366e = this.f773b.m761e().m1366e(this.f773b.m761e().m1372h());
        if (c0575oM1366e != null) {
            this.f779h.setText(new String(c0575oM1366e.getWord()));
        }
        this.f774c.setOnScrollListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0495b c0495bM761e = this.f773b.m761e();
        if (!this.f782k.m686d(i) && !c0495bM761e.m1369f()) {
            this.f782k.m687e(i);
            ((InputMethodManager) this.f777f.getSystemService("input_method")).hideSoftInputFromWindow(this.f779h.getWindowToken(), 0);
        } else {
            c0495bM761e.m1371g(c0495bM761e.m1364d(this.f783l + i));
            Intent intent = new Intent(this.f777f, (Class<?>) EtymaWordsActivity.class);
            intent.putExtra("etymaId", c0495bM761e.m1364d(this.f783l + i));
            startActivity(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        C0495b c0495bM761e = this.f773b.m761e();
        switch (menuItem.getItemId()) {
            case 1:
                c0495bM761e.m1367e();
                c0495bM761e.m1360b();
                m923b();
                break;
            case 2:
                c0495bM761e.m1370g();
                this.f782k.notifyDataSetChanged();
                break;
            case 3:
                startActivity(new Intent(this.f777f, (Class<?>) EtymaFreqActivity.class));
                break;
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (this.f776e == null) {
            this.f776e = new C0475b(this.f777f, this.f781j, this, this);
        }
        if (this.f776e.isShowing()) {
            this.f776e.dismiss();
            return false;
        }
        this.f776e.m1290a(this.f773b);
        return false;
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f774c.setBackgroundResource(this.f773b.m759c().m1380a());
        this.f778g.setBackgroundResource(this.f773b.m759c().f2039b);
        this.f774c.setDivider(getResources().getDrawable(this.f773b.m759c().m1386c()));
        this.f774c.setDividerHeight(1);
        this.f782k.notifyDataSetChanged();
        if (this.f773b.m759c().m1385b()) {
            this.f779h.setBackgroundResource(R.color.gray);
        } else {
            this.f779h.setBackgroundResource(R.color.white);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 0 && absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            int i2 = this.f784m + this.f783l;
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < 20 && i2 + i3 < this.f773b.m761e().f2006i; i3++) {
                arrayList.add(this.f773b.m761e().m1362c(i2 + i3));
            }
            this.f784m += arrayList.size();
            this.f782k.m681b((List) arrayList);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m923b();
    }
}
