package l9;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f26551a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f26551a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
