package com.ghosun.ecreader.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.ecreader.p035d.C0616d;
import com.ghosun.ecreader.p036e.C0617a;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class ContentsActivity extends Activity implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f2302a;

    /* JADX INFO: renamed from: b */
    private C0564d f2303b;

    /* JADX INFO: renamed from: c */
    private Context f2304c;

    /* JADX INFO: renamed from: d */
    private Button f2305d;

    /* JADX INFO: renamed from: e */
    private TextView f2306e;

    /* JADX INFO: renamed from: f */
    private Button f2307f;

    /* JADX INFO: renamed from: g */
    ImageView f2308g;

    /* JADX INFO: renamed from: h */
    private TextView f2309h;

    /* JADX INFO: renamed from: i */
    private TextView f2310i;

    /* JADX INFO: renamed from: j */
    private ListView f2311j;

    /* JADX INFO: renamed from: k */
    private C0206a f2312k;

    /* JADX INFO: renamed from: l */
    private LinearLayout f2313l;

    /* JADX INFO: renamed from: a */
    private void m1452a(boolean z, String str, String str2, boolean z2, String str3) {
        ViewOnClickListenerC0591b viewOnClickListenerC0591b = (z2 || z) ? new ViewOnClickListenerC0591b(this) : null;
        if (z) {
            this.f2305d = (Button) findViewById(R.id.ButtonTitleBarLeft);
            Button button = this.f2305d;
            if (str == null) {
                str = ConstantsUI.PREF_FILE_PATH;
            }
            button.setText(str);
            this.f2305d.setVisibility(0);
            this.f2305d.setOnClickListener(viewOnClickListenerC0591b);
        }
        if (z2) {
            this.f2307f = (Button) findViewById(R.id.ButtonTitleBarRight);
            Button button2 = this.f2307f;
            if (str3 == null) {
                str3 = ConstantsUI.PREF_FILE_PATH;
            }
            button2.setText(str3);
            this.f2307f.setVisibility(0);
            this.f2307f.setOnClickListener(viewOnClickListenerC0591b);
        }
        if (str2 != null) {
            this.f2306e = (TextView) findViewById(R.id.MarqueeTextTitleBarCenter);
            this.f2306e.setText(str2);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2302a = (MyApplication) getApplication();
        this.f2304c = this;
        this.f2303b = ((MyApplication) getApplication()).f629m;
        setContentView(R.layout.activity_contents);
        this.f2313l = (LinearLayout) findViewById(R.id.LinearLayout);
        m1452a(true, "返回", "目录", false, null);
        this.f2308g = (ImageView) findViewById(R.id.ImageViewBookPic);
        this.f2309h = (TextView) findViewById(R.id.TextViewName);
        this.f2310i = (TextView) findViewById(R.id.TextViewAuthor);
        this.f2311j = (ListView) findViewById(R.id.ListViewBooks);
        this.f2312k = new C0206a(this, this.f2311j, C0617a.class);
        this.f2311j.setAdapter((ListAdapter) this.f2312k);
        this.f2311j.setOnItemClickListener(this);
        int i = MyApplication.f545a.widthPixels / 4;
        int i2 = (i * 4) / 3;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f2308g.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        this.f2308g.setImageResource(R.drawable.bookdefault);
        new AsyncTaskC0590a(this, this.f2312k.f532a, this.f2303b.imgPath, i, i2, 0).m740a();
        this.f2309h.setText(this.f2303b.name);
        this.f2310i.setText(this.f2303b.author);
        this.f2312k.m676a(this.f2303b.chapterList);
        this.f2311j.setSelection(this.f2303b.readedChapter);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (this.f2303b.readedChapter != i) {
            this.f2303b.readedPosition = 0;
        }
        this.f2303b.readedChapter = i;
        setResult(-1);
        finish();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f2313l.setBackgroundColor(!this.f2302a.m759c().m1385b() ? -1 : -16777216);
        this.f2309h.setTextColor(!this.f2302a.m759c().m1385b() ? C0616d.f2477b : C0616d.f2476a);
        this.f2310i.setTextColor(!this.f2302a.m759c().m1385b() ? C0616d.f2477b : C0616d.f2476a);
    }
}
