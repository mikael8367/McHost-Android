package okhttp3.internal.ws;

import kotlin.jvm.internal.m;
import l.c;
import ph.g;
import ph.h;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebSocketProtocol {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WebSocketProtocol f29503a = new WebSocketProtocol();

    private WebSocketProtocol() {
    }

    public static String a(int i4) {
        if (i4 < 1000 || i4 >= 5000) {
            return c.e(i4, "Code must be in range [1000,5000): ");
        }
        if ((1004 > i4 || i4 >= 1007) && (1015 > i4 || i4 >= 3000)) {
            return null;
        }
        return f0.n("Code ", i4, " is reserved and may not be used.");
    }

    public static void b(g cursor, byte[] key) {
        long j;
        m.f(cursor, "cursor");
        m.f(key, "key");
        int length = key.length;
        int i4 = 0;
        do {
            byte[] bArr = cursor.f29999e;
            int i10 = cursor.f30000f;
            int i11 = cursor.C;
            if (bArr != null) {
                while (i10 < i11) {
                    int i12 = i4 % length;
                    bArr[i10] = (byte) (bArr[i10] ^ key[i12]);
                    i10++;
                    i4 = i12 + 1;
                }
            }
            long j10 = cursor.f29998d;
            h hVar = cursor.f29995a;
            m.c(hVar);
            if (j10 == hVar.f30003b) {
                throw new IllegalStateException("no more bytes");
            }
            j = cursor.f29998d;
        } while (cursor.I(j == -1 ? 0L : j + ((long) (cursor.C - cursor.f30000f))) != -1);
    }
}
