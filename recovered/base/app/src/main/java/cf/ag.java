package cf;

import java.io.DataOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f3244a = new ag();

    public static final void a(kotlin.jvm.internal.a0 a0Var, byte[] bArr, int i4) {
        if (i4 > 64) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i10 = 0; i10 < i4; i10++) {
            int iC = c(a0Var.f26120a + 2, bArr) + 6 + a0Var.f26120a;
            a0Var.f26120a = iC;
            if (iC > bArr.length) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
    }

    public static final int b(int i4, byte[] bArr) {
        if (i4 < 0 || i4 + 2 > bArr.length) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return (bArr[i4 + 1] & 255) | ((bArr[i4] & 255) << 8);
    }

    public static final int c(int i4, byte[] bArr) {
        if (i4 < 0 || i4 + 4 > bArr.length) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Iterator it = l3.L(0, 4).iterator();
        long j = 0;
        while (it.hasNext()) {
            j = (j << 8) | (((long) bArr[((wf.x) it).nextInt() + i4]) & 255);
        }
        if (j <= 65535) {
            return (int) j;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final int d(LinkedHashMap linkedHashMap, kotlin.jvm.internal.a0 a0Var, DataOutputStream dataOutputStream, String str) {
        byte[] bytes = str.getBytes(sg.a.f32173b);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (Arrays.equals((byte[]) entry.getValue(), bytes)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        if (setKeySet.size() > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!setKeySet.isEmpty()) {
            return ((Number) wf.m.D0(setKeySet)).intValue();
        }
        int i4 = a0Var.f26120a;
        if (i4 >= 65535) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        a0Var.f26120a = i4 + 1;
        linkedHashMap.put(Integer.valueOf(i4), bytes);
        dataOutputStream.writeByte(1);
        dataOutputStream.writeShort(bytes.length);
        dataOutputStream.write(bytes);
        return i4;
    }
}
