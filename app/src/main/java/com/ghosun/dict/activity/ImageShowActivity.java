package com.ghosun.dict.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.Display;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.ghosun.dict.R;
import com.tencent.p037mm.sdk.platformtools.Util;

/* JADX INFO: loaded from: classes.dex */
public class ImageShowActivity extends Activity {

    /* JADX INFO: renamed from: a */
    String f755a;

    /* JADX INFO: renamed from: b */
    ImageView f756b;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f755a = getIntent().getExtras().getString("IMGPATH");
        if (this.f755a.indexOf("-1.jpg") != -1) {
            this.f755a = this.f755a.replace("-1.jpg", Util.PHOTO_DEFAULT_EXT);
        } else if (this.f755a.indexOf("-2.jpg") != -1) {
            this.f755a = this.f755a.replace("-2.jpg", Util.PHOTO_DEFAULT_EXT);
        }
        requestWindowFeature(1);
        getWindow().setFlags(Util.BYTE_OF_KB, Util.BYTE_OF_KB);
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        setContentView(R.layout.activity_imageshow);
        this.f756b = (ImageView) findViewById(R.id.imageView1);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f756b.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.f756b.setVisibility(0);
        new AsyncTaskC0437r(this, this, this.f755a, 0, 0, 0, width, height).m740a();
    }
}
