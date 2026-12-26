package df;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 {
    public static String a(BufferedInputStream bufferedInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (byteArrayOutputStream.size() < 8192) {
            int i4 = bufferedInputStream.read();
            if (i4 < 0) {
                throw new IOException("Incomplete router response.");
            }
            if (i4 == 10) {
                String string = byteArrayOutputStream.toString("US-ASCII");
                kotlin.jvm.internal.m.e(string, "toString(...)");
                return sg.k.Y0(string, '\r');
            }
            byteArrayOutputStream.write(i4);
        }
        throw new IOException("Router response line too long.");
    }

    public static vf.g b(BufferedInputStream bufferedInputStream) throws IOException {
        Integer numA0;
        int length = 0;
        String str = (String) wf.m.n0(1, sg.k.G0(a(bufferedInputStream), new char[]{' '}, 6));
        if (str == null || (numA0 = sg.r.a0(str)) == null) {
            throw new IOException("Invalid router response.");
        }
        int iIntValue = numA0.intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            String strA = a(bufferedInputStream);
            length += strA.length();
            if (length > 16384) {
                throw new IOException("Router headers too large.");
            }
            if (strA.length() == 0) {
                if (300 <= iIntValue && iIntValue < 400) {
                    return new vf.g(numA0, "");
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                String str2 = (String) linkedHashMap.get("transfer-encoding");
                if (str2 != null && str2.equalsIgnoreCase("chunked")) {
                    do {
                        Long lB0 = sg.r.b0(16, sg.k.V0(sg.k.P0(a(bufferedInputStream), ';')).toString());
                        if (lB0 == null) {
                            throw new IOException("Invalid router chunk.");
                        }
                        long jLongValue = lB0.longValue();
                        if (jLongValue != 0) {
                            c(byteArrayOutputStream, bufferedInputStream, jLongValue);
                        }
                    } while (a(bufferedInputStream).length() <= 0);
                    throw new IOException("Invalid router chunk ending.");
                }
                if (!linkedHashMap.containsKey("content-length")) {
                    while (true) {
                        int i4 = bufferedInputStream.read();
                        if (i4 < 0) {
                            break;
                        }
                        if (byteArrayOutputStream.size() >= 1048576) {
                            throw new IOException("Router response too large.");
                        }
                        byteArrayOutputStream.write(i4);
                    }
                } else {
                    Long lC0 = sg.r.c0((String) wf.z.m0("content-length", linkedHashMap));
                    if (lC0 == null) {
                        throw new IOException("Invalid router length.");
                    }
                    c(byteArrayOutputStream, bufferedInputStream, lC0.longValue());
                }
                return new vf.g(numA0, byteArrayOutputStream.toString("UTF-8"));
            }
            String lowerCase = sg.k.P0(strA, ':').toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            linkedHashMap.put(lowerCase, sg.k.V0(sg.k.K0(':', strA, strA)).toString());
        }
    }

    public static final void c(ByteArrayOutputStream byteArrayOutputStream, BufferedInputStream bufferedInputStream, long j) throws IOException {
        if (j < 0 || j > 1048576 - byteArrayOutputStream.size()) {
            throw new IOException("Router response too large.");
        }
        int i4 = (int) j;
        for (int i10 = 0; i10 < i4; i10++) {
            int i11 = bufferedInputStream.read();
            if (i11 < 0) {
                throw new IOException("Incomplete router response.");
            }
            byteArrayOutputStream.write(i11);
        }
    }
}
