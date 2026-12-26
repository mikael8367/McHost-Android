package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zw0 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f15807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15809d;

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[PHI: r8
      0x003c: PHI (r8v13 int) = (r8v0 int), (r8v16 int) binds: [B:17:0x0032, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public zw0(String str, byte[] bArr, int i4, int i10) {
        byte b10;
        boolean z2 = true;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals("com.android.capture.fps")) {
                    if (i10 != 23) {
                        z2 = false;
                    } else if (bArr.length == 4) {
                        i10 = 23;
                    } else {
                        i10 = 23;
                        z2 = false;
                    }
                    iz.l(z2);
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    if (i10 != 75) {
                        z2 = false;
                    } else if (bArr.length == 1 && ((b10 = bArr[0]) == 0 || b10 == 1)) {
                        i10 = 75;
                    } else {
                        i10 = 75;
                        z2 = false;
                    }
                    iz.l(z2);
                }
                break;
            case 1011693540:
                if (str.equals("auxiliary.tracks.length")) {
                    if (i10 != 78) {
                        z2 = false;
                    } else if (bArr.length == 8) {
                        i10 = 78;
                    } else {
                        i10 = 78;
                        z2 = false;
                    }
                    iz.l(z2);
                }
                break;
            case 1098277265:
                if (str.equals("auxiliary.tracks.offset")) {
                    if (i10 != 78) {
                        z2 = false;
                    } else if (bArr.length == 8) {
                        i10 = 78;
                    } else {
                        i10 = 78;
                        z2 = false;
                    }
                    iz.l(z2);
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    iz.l(i10 == 0);
                }
                break;
        }
        this.f15806a = str;
        this.f15807b = bArr;
        this.f15808c = i4;
        this.f15809d = i10;
    }

    public final ArrayList b() {
        iz.P("Metadata is not an auxiliary tracks map", this.f15806a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.f15807b;
        byte b10 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < b10; i4++) {
            arrayList.add(Integer.valueOf(bArr[i4 + 2] & 255));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zw0.class == obj.getClass()) {
            zw0 zw0Var = (zw0) obj;
            if (this.f15806a.equals(zw0Var.f15806a) && Arrays.equals(this.f15807b, zw0Var.f15807b) && this.f15808c == zw0Var.f15808c && this.f15809d == zw0Var.f15809d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f15807b) + ((this.f15806a.hashCode() + 527) * 31)) * 31) + this.f15808c) * 31) + this.f15809d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    public final String toString() {
        String string;
        String str = this.f15806a;
        byte[] bArr = this.f15807b;
        int i4 = this.f15809d;
        if (i4 != 0) {
            if (i4 == 1) {
                String str2 = zr0.f15760a;
                string = new String(bArr, StandardCharsets.UTF_8);
            } else if (i4 == 23) {
                string = String.valueOf(Float.intBitsToFloat(bp1.K(bArr)));
            } else if (i4 == 67) {
                string = String.valueOf(bp1.K(bArr));
            } else if (i4 == 75) {
                string = String.valueOf(Byte.toUnsignedInt(bArr[0]));
            } else if (i4 != 78) {
                String str3 = zr0.f15760a;
                string = j81.f9322f.f().g(bArr.length, bArr);
            } else {
                string = String.valueOf(new bn0(bArr).j());
            }
        } else if (str.equals("auxiliary.tracks.map")) {
            ArrayList arrayListB = b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("track types = ");
            bp1.H(sb2, arrayListB.iterator(), ",");
            string = sb2.toString();
        } else {
            String str4 = zr0.f15760a;
            string = j81.f9322f.f().g(bArr.length, bArr);
        }
        return s.f0.q(new StringBuilder(String.valueOf(str).length() + 18 + String.valueOf(string).length()), "mdta: key=", str, ", value=", string);
    }
}
