package ph;

import cf.th;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f29966a = new g();

    public static final boolean a(int i4, int i10, int i11, byte[] a10, byte[] b10) {
        kotlin.jvm.internal.m.f(a10, "a");
        kotlin.jvm.internal.m.f(b10, "b");
        for (int i12 = 0; i12 < i11; i12++) {
            if (a10[i12 + i4] != b10[i12 + i10]) {
                return false;
            }
        }
        return true;
    }

    public static final a0 b(f0 f0Var) {
        kotlin.jvm.internal.m.f(f0Var, "<this>");
        return new a0(f0Var);
    }

    public static final b0 c(h0 h0Var) {
        kotlin.jvm.internal.m.f(h0Var, "<this>");
        return new b0(h0Var);
    }

    public static void d(long j, h hVar, int i4, ArrayList arrayList, int i10, int i11, ArrayList arrayList2) {
        int i12;
        int i13;
        ArrayList arrayList3;
        long j10;
        int i14;
        int i15 = i4;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i10 >= i11) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i16 = i10; i16 < i11; i16++) {
            if (((k) arrayList4.get(i16)).d() < i15) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        k kVar = (k) arrayList.get(i10);
        k kVar2 = (k) arrayList4.get(i11 - 1);
        if (i15 == kVar.d()) {
            int iIntValue = ((Number) arrayList5.get(i10)).intValue();
            int i17 = i10 + 1;
            k kVar3 = (k) arrayList4.get(i17);
            i12 = i17;
            i13 = iIntValue;
            kVar = kVar3;
        } else {
            i12 = i10;
            i13 = -1;
        }
        if (kVar.i(i15) == kVar2.i(i15)) {
            int iMin = Math.min(kVar.d(), kVar2.d());
            int i18 = 0;
            for (int i19 = i15; i19 < iMin && kVar.i(i19) == kVar2.i(i19); i19++) {
                i18++;
            }
            long j11 = 4;
            long j12 = (hVar.f30003b / j11) + j + ((long) 2) + ((long) i18) + 1;
            hVar.C0(-i18);
            hVar.C0(i13);
            int i20 = i15 + i18;
            while (i15 < i20) {
                hVar.C0(kVar.i(i15) & 255);
                i15++;
            }
            if (i12 + 1 == i11) {
                if (i20 != ((k) arrayList4.get(i12)).d()) {
                    throw new IllegalStateException("Check failed.");
                }
                hVar.C0(((Number) arrayList5.get(i12)).intValue());
                return;
            } else {
                h hVar2 = new h();
                hVar.C0(((int) ((hVar2.f30003b / j11) + j12)) * (-1));
                d(j12, hVar2, i20, arrayList4, i12, i11, arrayList5);
                hVar.z0(hVar2);
                return;
            }
        }
        int i21 = 1;
        for (int i22 = i12 + 1; i22 < i11; i22++) {
            if (((k) arrayList4.get(i22 - 1)).i(i15) != ((k) arrayList4.get(i22)).i(i15)) {
                i21++;
            }
        }
        long j13 = 4;
        long j14 = (hVar.f30003b / j13) + j + ((long) 2) + ((long) (i21 * 2));
        hVar.C0(i21);
        hVar.C0(i13);
        for (int i23 = i12; i23 < i11; i23++) {
            int i24 = ((k) arrayList4.get(i23)).i(i15);
            if (i23 == i12 || i24 != ((k) arrayList4.get(i23 - 1)).i(i15)) {
                hVar.C0(i24 & 255);
            }
        }
        h hVar3 = new h();
        int i25 = i12;
        while (i25 < i11) {
            byte bI = ((k) arrayList4.get(i25)).i(i15);
            int i26 = i25 + 1;
            int i27 = i26;
            while (true) {
                if (i27 >= i11) {
                    i27 = i11;
                    break;
                } else if (bI != ((k) arrayList4.get(i27)).i(i15)) {
                    break;
                } else {
                    i27++;
                }
            }
            if (i26 == i27 && i15 + 1 == ((k) arrayList4.get(i25)).d()) {
                hVar.C0(((Number) arrayList5.get(i25)).intValue());
                arrayList3 = arrayList5;
                j10 = j14;
                i14 = i27;
            } else {
                hVar.C0(((int) ((hVar3.f30003b / j13) + j14)) * (-1));
                arrayList3 = arrayList5;
                j10 = j14;
                i14 = i27;
                d(j10, hVar3, i15 + 1, arrayList, i25, i14, arrayList3);
                arrayList4 = arrayList;
            }
            j14 = j10;
            i25 = i14;
            arrayList5 = arrayList3;
        }
        hVar.z0(hVar3);
    }

    public static final void e(long j, long j10, long j11) {
        if ((j10 | j11) < 0 || j10 > j || j - j10 < j11) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j10 + " byteCount=" + j11);
        }
    }

    public static final boolean f(AssertionError assertionError) {
        Logger logger = w.f30039a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? sg.k.e0(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    public static x g(k... kVarArr) {
        if (kVarArr.length == 0) {
            return new x(new k[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(new wf.j(kVarArr, false));
        wf.q.W(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(-1);
        }
        int length = kVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            arrayList2.set(th.f(arrayList, kVarArr[i10]), Integer.valueOf(i11));
            i10++;
            i11++;
        }
        if (((k) arrayList.get(0)).d() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i12 = 0;
        while (i12 < arrayList.size()) {
            k prefix = (k) arrayList.get(i12);
            int i13 = i12 + 1;
            int i14 = i13;
            while (i14 < arrayList.size()) {
                k kVar = (k) arrayList.get(i14);
                kVar.getClass();
                kotlin.jvm.internal.m.f(prefix, "prefix");
                if (!kVar.l(0, prefix, prefix.d())) {
                    break;
                }
                if (kVar.d() == prefix.d()) {
                    throw new IllegalArgumentException(("duplicate option: " + kVar).toString());
                }
                if (((Number) arrayList2.get(i14)).intValue() > ((Number) arrayList2.get(i12)).intValue()) {
                    arrayList.remove(i14);
                    arrayList2.remove(i14);
                } else {
                    i14++;
                }
            }
            i12 = i13;
        }
        h hVar = new h();
        d(0L, hVar, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i15 = (int) (hVar.f30003b / ((long) 4));
        int[] iArr = new int[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            iArr[i16] = hVar.readInt();
        }
        Object[] objArrCopyOf = Arrays.copyOf(kVarArr, kVarArr.length);
        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
        return new x((k[]) objArrCopyOf, iArr);
    }

    public static final c h(Socket socket) throws IOException {
        Logger logger = w.f30039a;
        g0 g0Var = new g0(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.m.e(outputStream, "getOutputStream(...)");
        return new c(0, g0Var, new c(1, outputStream, g0Var));
    }

    public static final d i(File file) {
        Logger logger = w.f30039a;
        return new d(new FileInputStream(file), j0.f30004d);
    }

    public static final d j(InputStream inputStream) {
        Logger logger = w.f30039a;
        kotlin.jvm.internal.m.f(inputStream, "<this>");
        return new d(inputStream, new j0());
    }

    public static final d k(Socket socket) throws IOException {
        Logger logger = w.f30039a;
        g0 g0Var = new g0(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.m.e(inputStream, "getInputStream(...)");
        return new d(g0Var, new d(inputStream, g0Var));
    }
}
