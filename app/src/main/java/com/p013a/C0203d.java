package com.p013a;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.a.d */
/* JADX INFO: loaded from: classes.dex */
public class C0203d {
    /* JADX INFO: renamed from: a */
    public static String m662a(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.reset();
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArrDigest.length; i++) {
            if (Integer.toHexString(bArrDigest[i] & 255).length() == 1) {
                stringBuffer.append("0").append(Integer.toHexString(bArrDigest[i] & 255));
            } else {
                stringBuffer.append(Integer.toHexString(bArrDigest[i] & 255));
            }
        }
        return stringBuffer.toString();
    }
}
