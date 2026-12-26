package q9;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 implements Comparable {
    public static int c(byte b10) {
        return (b10 >> 5) & 7;
    }

    public static t0 d(byte... bArr) {
        bArr.getClass();
        v0 v0Var = new v0(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return a.k(v0Var);
        } finally {
            try {
                v0Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final t0 b(Class cls) throws s0 {
        if (cls.isInstance(this)) {
            return (t0) cls.cast(this);
        }
        throw new s0(com.google.android.recaptcha.internal.a.l("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public abstract int zza();
}
