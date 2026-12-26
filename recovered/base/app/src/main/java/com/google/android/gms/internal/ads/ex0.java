package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ex0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rh f7757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f7758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f7759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f7760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f7761e;

    public ex0(rh rhVar, File file, File file2, File file3) {
        this.f7757a = rhVar;
        this.f7758b = file;
        this.f7759c = file3;
        this.f7760d = file2;
    }

    public final byte[] a() throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrA;
        FileInputStream fileInputStream2 = null;
        if (this.f7761e == null) {
            try {
                fileInputStream = new FileInputStream(this.f7760d);
                try {
                    oo1 oo1Var = qo1.f12119b;
                    ArrayList arrayList = new ArrayList();
                    int iMin = 256;
                    while (true) {
                        byte[] bArr = new byte[iMin];
                        int i4 = 0;
                        while (i4 < iMin) {
                            int i10 = fileInputStream.read(bArr, i4, iMin - i4);
                            if (i10 == -1) {
                                break;
                            }
                            i4 += i10;
                        }
                        oo1 oo1VarT = i4 == 0 ? null : qo1.t(bArr, 0, i4);
                        if (oo1VarT == null) {
                            break;
                        }
                        arrayList.add(oo1VarT);
                        iMin = Math.min(iMin + iMin, 8192);
                    }
                    bArrA = qo1.v(arrayList).a();
                    b9.b.d(fileInputStream);
                } catch (IOException unused) {
                    b9.b.d(fileInputStream);
                    bArrA = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    b9.b.d(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
            this.f7761e = bArrA;
        }
        byte[] bArr2 = this.f7761e;
        if (bArr2 == null) {
            return null;
        }
        return Arrays.copyOf(bArr2, bArr2.length);
    }
}
