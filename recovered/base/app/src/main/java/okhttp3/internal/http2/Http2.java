package okhttp3.internal.http2;

import kj.d;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.internal.Util;
import ph.k;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Http2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Http2 f29271a = new Http2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f29272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f29273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f29274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f29275e;

    static {
        k kVar = k.f30008d;
        f29272b = d.i("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f29273c = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f29274d = new String[64];
        String[] strArr = new String[256];
        for (int i4 = 0; i4 < 256; i4++) {
            String binaryString = Integer.toBinaryString(i4);
            m.e(binaryString, "toBinaryString(it)");
            strArr[i4] = r.U(Util.h("%8s", binaryString), ' ', '0');
        }
        f29275e = strArr;
        String[] strArr2 = f29274d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i10 = iArr[0];
        strArr2[i10 | 8] = c.n(new StringBuilder(), strArr2[i10], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr2[i11];
            int i13 = iArr[0];
            String[] strArr3 = f29274d;
            int i14 = i13 | i12;
            strArr3[i14] = strArr3[i13] + '|' + strArr3[i12];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i13]);
            sb2.append('|');
            strArr3[i14 | 8] = c.n(sb2, strArr3[i12], "|PADDED");
        }
        int length = f29274d.length;
        for (int i15 = 0; i15 < length; i15++) {
            String[] strArr4 = f29274d;
            if (strArr4[i15] == null) {
                strArr4[i15] = f29275e[i15];
            }
        }
    }

    private Http2() {
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    public static String a(boolean z2, int i4, int i10, int i11, int i12) {
        String strV;
        String str;
        String[] strArr = f29273c;
        String strH = i11 < strArr.length ? strArr[i11] : Util.h("0x%02x", Integer.valueOf(i11));
        if (i12 == 0) {
            strV = "";
        } else {
            String[] strArr2 = f29275e;
            if (i11 == 2 || i11 == 3) {
                strV = strArr2[i12];
            } else if (i11 == 4 || i11 == 6) {
                strV = i12 == 1 ? "ACK" : strArr2[i12];
            } else if (i11 == 7 || i11 == 8) {
                strV = strArr2[i12];
            } else {
                String[] strArr3 = f29274d;
                if (i12 < strArr3.length) {
                    str = strArr3[i12];
                    m.c(str);
                } else {
                    str = strArr2[i12];
                }
                if (i11 != 5 || (i12 & 4) == 0) {
                    strV = (i11 != 0 || (i12 & 32) == 0) ? str : r.V(str, "PRIORITY", "COMPRESSED");
                } else {
                    strV = r.V(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return Util.h("%s 0x%08x %5d %-13s %s", z2 ? "<<" : ">>", Integer.valueOf(i4), Integer.valueOf(i10), strH, strV);
    }
}
