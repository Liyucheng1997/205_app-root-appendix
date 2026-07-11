package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0224a;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.dict.p031f.C0582v;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class NetBookLibDownActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f878a;

    /* JADX INFO: renamed from: b */
    Context f879b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f880c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f881d;

    /* JADX INFO: renamed from: e */
    private TextView f882e;

    /* JADX INFO: renamed from: f */
    private ImageButton f883f;

    /* JADX INFO: renamed from: g */
    private Button f884g;

    /* JADX INFO: renamed from: h */
    ImageView f885h;

    /* JADX INFO: renamed from: i */
    private TextView f886i;

    /* JADX INFO: renamed from: j */
    private TextView f887j;

    /* JADX INFO: renamed from: k */
    private Button f888k;

    /* JADX INFO: renamed from: l */
    TextView f889l;

    /* JADX INFO: renamed from: m */
    private C0582v f890m;

    /* JADX INFO: renamed from: a */
    private void m961a() {
        AsyncTaskC0273bc asyncTaskC0273bc = new AsyncTaskC0273bc(this, this.f879b, false);
        asyncTaskC0273bc.m708a("book_id", String.valueOf(this.f890m.b_id));
        asyncTaskC0273bc.f565i = "http://dict.dicts.cn/dict/service/Dict/GetBookDetail.svc";
        asyncTaskC0273bc.m710a();
    }

    /* JADX INFO: renamed from: a */
    private void m963a(C0582v c0582v) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f879b);
        builder.setCancelable(true);
        builder.setTitle("确定下载么？");
        builder.setPositiveButton("确定", new DialogInterfaceOnClickListenerC0275be(this, c0582v));
        builder.setNegativeButton("取消", (DialogInterface.OnClickListener) null);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m966b(C0582v c0582v) {
        AsyncTaskC0276bf asyncTaskC0276bf = new AsyncTaskC0276bf(this, this.f879b, true, c0582v);
        asyncTaskC0276bf.f560d = false;
        asyncTaskC0276bf.f561e = false;
        asyncTaskC0276bf.f562f = true;
        asyncTaskC0276bf.f567k = String.valueOf(MyApplication.f552h) + c0582v.b_code + ".zip";
        asyncTaskC0276bf.f565i = c0582v.b_addr;
        asyncTaskC0276bf.m712a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m968c(C0582v c0582v) {
        new AsyncTaskC0277bg(this, c0582v).execute(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                C0564d c0564dM781a = new C0224a(this.f879b).m781a(this.f890m.b_code);
                if (new File(String.valueOf(MyApplication.f552h) + FilePathGenerator.ANDROID_DIR_SEP + this.f890m.b_code).exists() && c0564dM781a != null) {
                    Toast.makeText(this.f879b, "已经下载！", 0).show();
                } else {
                    m963a(this.f890m);
                }
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f890m = (C0582v) getIntent().getSerializableExtra("NetBookVo");
        this.f878a = (MyApplication) getApplicationContext();
        this.f879b = this;
        setContentView(R.layout.activity_netbooklibdown);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f880c = (LinearLayout) findViewById(R.id.background);
        this.f880c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f881d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f881d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f882e = (TextView) findViewById(R.id.titlebar_center);
        this.f882e.setText(this.f890m.b_chname);
        this.f882e.setVisibility(0);
        this.f883f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f883f.setVisibility(0);
        this.f883f.setOnClickListener(this);
        this.f884g = (Button) findViewById(R.id.titlebar_right);
        this.f884g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f884g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f884g.setVisibility(8);
        this.f884g.setOnClickListener(this);
        this.f885h = (ImageView) findViewById(R.id.imageView1);
        this.f886i = (TextView) findViewById(R.id.textView2);
        this.f886i.setText(this.f890m.b_chname);
        this.f887j = (TextView) findViewById(R.id.textView4);
        this.f887j.setText(this.f890m.auth_chname);
        this.f888k = (Button) findViewById(R.id.button1);
        this.f888k.setBackgroundResource(myApplication.m759c().f2041d);
        this.f888k.setOnClickListener(this);
        this.f889l = (TextView) findViewById(R.id.textView7);
        m961a();
    }
}
