package com.ghosun.dict.p031f;

import com.tencent.p037mm.sdk.ConstantsUI;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p000a.p001a.p002a.C0000a;

/* JADX INFO: renamed from: com.ghosun.dict.f.d */
/* JADX INFO: loaded from: classes.dex */
public class C0564d extends C0000a {
    public File file;
    public String imgPath;
    public String name;
    public String netBookId;
    public String path;
    public long readtime;
    public int word_count = 0;
    public String author = ConstantsUI.PREF_FILE_PATH;
    public String profile = ConstantsUI.PREF_FILE_PATH;
    public int isTranslate = 0;
    public int version = 0;
    public int chapterCount = 0;
    public List chapterList = new ArrayList();
    public int readedChapter = 0;
    public int readedPosition = 0;
    public int state = 0;
    public int BookScore = 0;

    public C0566f getReadChapterVo() {
        if (this.readedChapter < 0) {
            this.readedChapter = 0;
        }
        if (this.readedChapter >= this.chapterList.size()) {
            this.readedChapter = this.chapterList.size() - 1;
        }
        return (C0566f) this.chapterList.get(this.readedChapter);
    }

    public void setPath(String str) {
        this.path = str;
        this.file = new File(str);
    }
}
