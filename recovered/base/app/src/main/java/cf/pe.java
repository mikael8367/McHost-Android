package cf;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4607a = new a("SHA-256", "10822d818c1f2c7d423092a235f3f04bd0eb915b2298b204ed1697d7a0dd9539", false);

    public static boolean a(File file) throws NoSuchAlgorithmException, IOException {
        kotlin.jvm.internal.m.f(file, "file");
        if (file.isFile() && file.length() == 93876523) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int i4 = fileInputStream.read(bArr);
                    if (i4 < 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i4);
                }
                fileInputStream.close();
                byte[] bArrDigest = messageDigest.digest();
                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                if (kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new ab(25), 30), f4607a.f3176b)) {
                    return true;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        return false;
    }
}
