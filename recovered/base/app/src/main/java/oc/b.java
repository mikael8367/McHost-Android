package oc;

import af.s3;
import ag.g;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import androidx.room.p0;
import b4.a0;
import bh.e;
import com.google.android.gms.internal.ads.q3;
import com.google.android.gms.internal.ads.ru0;
import com.google.android.gms.internal.ads.sy0;
import com.google.android.gms.internal.ads.y0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import d8.d;
import ea.p;
import f2.s;
import f2.t;
import f2.v;
import f2.w;
import f9.c;
import fe.f;
import i5.h;
import id.q;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import kotlin.jvm.internal.m;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class b implements l4.b, g, ch.a, d8.b, d, p, v, w, c, fb.a, h5.b, jb.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f28602b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28603a;

    public /* synthetic */ b(int i4) {
        this.f28603a = i4;
    }

    public static Typeface j(String str, s sVar, int i4) {
        if (i4 == 0 && m.a(sVar, s.f21564e) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iG = p0.g(i4, sVar);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iG) : Typeface.create(str, iG);
    }

    public static boolean l(d4.b bVar, Editable editable, int i4, int i10, boolean z2) {
        int iMin;
        if (editable != null && i4 >= 0 && i10 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z2) {
                    int iMax = Math.max(i4, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z8 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z8) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z8) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z8 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i10, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z10 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z10) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z10) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z10 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i4, 0);
                    iMin = Math.min(selectionEnd + i10, editable.length());
                }
                a0[] a0VarArr = (a0[]) editable.getSpans(selectionStart, iMin, a0.class);
                if (a0VarArr != null && a0VarArr.length > 0) {
                    for (a0 a0Var : a0VarArr) {
                        int spanStart = editable.getSpanStart(a0Var);
                        int spanEnd = editable.getSpanEnd(a0Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    bVar.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    bVar.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // f2.w
    public Typeface b(int i4, s sVar) {
        return j(null, sVar, i4);
    }

    @Override // jb.d
    public String c() {
        return null;
    }

    @Override // ea.p
    public Object d(IBinder iBinder) {
        int i4 = da.c.f19494b;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHpoaService");
        return iInterfaceQueryLocalInterface instanceof da.d ? (da.d) iInterfaceQueryLocalInterface : new da.b(iBinder, "com.google.android.play.core.hsdp.protocol.IHpoaService", 7);
    }

    @Override // h5.b
    public h5.c e(ru0 ru0Var) {
        return new h((Context) ru0Var.f12521d, (String) ru0Var.f12522e, (sy0) ru0Var.f12523f, ru0Var.f12519b, ru0Var.f12520c);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020 A[DONT_INVERT, PHI: r5
      0x0020: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:5:0x0019, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // f9.c
    public y0 f(Context context, String str, f9.b bVar) {
        switch (this.f28603a) {
            case 17:
                y0 y0Var = new y0();
                int iA = bVar.a(context, str, true);
                y0Var.f14686b = iA;
                if (iA != 0) {
                    y0Var.f14687c = 1;
                } else {
                    int iC = bVar.c(context, str);
                    y0Var.f14685a = iC;
                    if (iC != 0) {
                        y0Var.f14687c = -1;
                    }
                }
                return y0Var;
            default:
                y0 y0Var2 = new y0();
                y0Var2.f14685a = bVar.c(context, str);
                int i4 = 1;
                int iA2 = bVar.a(context, str, true);
                y0Var2.f14686b = iA2;
                int i10 = y0Var2.f14685a;
                if (i10 == 0) {
                    i10 = 0;
                    if (iA2 == 0) {
                        i4 = 0;
                    } else if (i10 >= iA2) {
                        i4 = -1;
                    }
                } else if (i10 >= iA2) {
                    i4 = -1;
                }
                y0Var2.f14687c = i4;
                return y0Var2;
        }
    }

    @Override // f2.w
    public Typeface g(t tVar, s sVar, int i4) {
        String strConcat = tVar.f21567d;
        int i10 = sVar.f21566a / 100;
        if (i10 >= 0 && i10 < 2) {
            strConcat = strConcat.concat("-thin");
        } else if (2 <= i10 && i10 < 4) {
            strConcat = strConcat.concat("-light");
        } else if (i10 != 4) {
            if (i10 == 5) {
                strConcat = strConcat.concat("-medium");
            } else if ((6 > i10 || i10 >= 8) && 8 <= i10 && i10 < 11) {
                strConcat = strConcat.concat("-black");
            }
        }
        Typeface typeface = null;
        if (strConcat.length() != 0) {
            Typeface typefaceJ = j(strConcat, sVar, i4);
            if (!m.a(typefaceJ, Typeface.create(Typeface.DEFAULT, p0.g(i4, sVar))) && !m.a(typefaceJ, j(null, sVar, i4))) {
                typeface = typefaceJ;
            }
        }
        return typeface == null ? j(tVar.f21567d, sVar, i4) : typeface;
    }

    @Override // fb.a
    public void h(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:335:0x064f  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:340:0x065c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:373:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069 A[EDGE_INSN: B:39:0x0069->B:42:0x0070 BREAK  A[LOOP:0: B:24:0x0047->B:36:0x0062]] */
    /* JADX WARN: Code duplicated, block: B:40:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006e A[EDGE_INSN: B:41:0x006e->B:42:0x0070 BREAK  A[LOOP:0: B:24:0x0047->B:36:0x0062]] */
    /* JADX WARN: Code duplicated, block: B:426:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x0067 A[SYNTHETIC] */
    public od.b k(String str, id.a aVar) {
        f fVar;
        int i4;
        int i10;
        int i11;
        boolean z2;
        boolean z8;
        boolean z10;
        boolean z11;
        char c10;
        int i12;
        int i13;
        boolean z12;
        boolean z13;
        char cCharAt;
        int i14;
        int[] iArr = he.b.f23370a;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        boolean zEquals = "Shift_JIS".equals("ISO-8859-1");
        int i15 = 1;
        f fVar2 = f.BYTE;
        if (!zEquals) {
            i13 = 0;
            z12 = false;
            z13 = false;
            while (true) {
                if (i13 < str.length()) {
                    cCharAt = str.charAt(i13);
                    if (cCharAt >= '0') {
                        if (cCharAt < '`') {
                            i14 = iArr[cCharAt];
                        } else {
                            i14 = -1;
                        }
                        if (i14 != -1) {
                            z12 = true;
                        }
                    } else {
                        if (cCharAt < '`') {
                            i14 = iArr[cCharAt];
                        } else {
                            i14 = -1;
                        }
                        if (i14 != -1) {
                            z12 = true;
                        }
                    }
                    i13++;
                } else {
                    if (z12) {
                        fVar = f.ALPHANUMERIC;
                        break;
                    }
                    if (z13) {
                        fVar = f.NUMERIC;
                        break;
                    }
                }
                fVar = fVar2;
                break;
            }
        }
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                i13 = 0;
                z12 = false;
                z13 = false;
                while (true) {
                    if (i13 < str.length()) {
                        cCharAt = str.charAt(i13);
                        if (cCharAt >= '0' || cCharAt > '9') {
                            if (cCharAt < '`') {
                                i14 = iArr[cCharAt];
                            } else {
                                i14 = -1;
                            }
                            if (i14 != -1) {
                                z12 = true;
                            }
                        } else {
                            z13 = true;
                        }
                        i13++;
                    } else {
                        if (z12) {
                            fVar = f.ALPHANUMERIC;
                            break;
                        }
                        if (z13) {
                            fVar = f.NUMERIC;
                            break;
                        }
                    }
                    fVar = fVar2;
                    break;
                }
            }
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    fVar = f.KANJI;
                } else {
                    int i17 = bytes[i16] & 255;
                    if ((i17 < 129 || i17 > 159) && (i17 < 224 || i17 > 235)) {
                        i13 = 0;
                        z12 = false;
                        z13 = false;
                        while (true) {
                            if (i13 < str.length()) {
                                cCharAt = str.charAt(i13);
                                if (cCharAt >= '0') {
                                    if (cCharAt < '`') {
                                        i14 = iArr[cCharAt];
                                    } else {
                                        i14 = -1;
                                    }
                                    if (i14 != -1) {
                                        z12 = true;
                                    }
                                } else {
                                    if (cCharAt < '`') {
                                        i14 = iArr[cCharAt];
                                    } else {
                                        i14 = -1;
                                    }
                                    if (i14 != -1) {
                                        z12 = true;
                                    }
                                }
                                i13++;
                            } else {
                                if (z12) {
                                    fVar = f.ALPHANUMERIC;
                                    break;
                                }
                                if (z13) {
                                    fVar = f.NUMERIC;
                                    break;
                                }
                            }
                            fVar = fVar2;
                            break;
                        }
                    }
                    i16 += 2;
                }
            }
        } catch (UnsupportedEncodingException unused) {
        }
        od.a aVar2 = new od.a();
        aVar2.c(fVar.f21725b, 4);
        od.a aVar3 = new od.a();
        int iOrdinal = fVar.ordinal();
        int i18 = 8;
        char c11 = 2;
        char c12 = '\n';
        if (iOrdinal == 1) {
            int length2 = str.length();
            int i19 = 0;
            while (i19 < length2) {
                int iCharAt = str.charAt(i19) - '0';
                int i20 = i19 + 2;
                if (i20 < length2) {
                    aVar3.c(((str.charAt(i19 + 1) - '0') * 10) + (iCharAt * 100) + (str.charAt(i20) - '0'), 10);
                    i19 += 3;
                } else {
                    i19++;
                    if (i19 < length2) {
                        aVar3.c((iCharAt * 10) + (str.charAt(i19) - '0'), 7);
                        i19 = i20;
                    } else {
                        aVar3.c(iCharAt, 4);
                    }
                }
            }
        } else if (iOrdinal == 2) {
            int length3 = str.length();
            int i21 = 0;
            while (i21 < length3) {
                char cCharAt2 = str.charAt(i21);
                int i22 = cCharAt2 < '`' ? iArr[cCharAt2] : -1;
                if (i22 == -1) {
                    throw new q();
                }
                char c13 = c11;
                int i23 = i21 + 1;
                if (i23 < length3) {
                    char cCharAt3 = str.charAt(i23);
                    int i24 = cCharAt3 < '`' ? iArr[cCharAt3] : -1;
                    if (i24 == -1) {
                        throw new q();
                    }
                    aVar3.c((i22 * 45) + i24, 11);
                    i21 += 2;
                } else {
                    aVar3.c(i22, 6);
                    i21 = i23;
                }
                c11 = c13;
            }
        } else if (iOrdinal == 4) {
            try {
                for (byte b10 : str.getBytes("ISO-8859-1")) {
                    aVar3.c(b10, 8);
                }
            } catch (UnsupportedEncodingException e10) {
                throw new q(e10);
            }
        } else {
            if (iOrdinal != 6) {
                throw new q("Invalid mode: ".concat(String.valueOf(fVar)));
            }
            try {
                byte[] bytes2 = str.getBytes("Shift_JIS");
                if (bytes2.length % 2 != 0) {
                    throw new q("Kanji byte size not even");
                }
                int length4 = bytes2.length - 1;
                for (int i25 = 0; i25 < length4; i25 += 2) {
                    int i26 = ((bytes2[i25] & 255) << 8) | (bytes2[i25 + 1] & 255);
                    int i27 = 33088;
                    if (i26 >= 33088 && i26 <= 40956) {
                        i12 = i26 - i27;
                    } else if (i26 < 57408 || i26 > 60351) {
                        i12 = -1;
                    } else {
                        i27 = 49472;
                        i12 = i26 - i27;
                    }
                    if (i12 == -1) {
                        throw new q("Invalid byte sequence");
                    }
                    aVar3.c(((i12 >> 8) * 192) + (i12 & 255), 13);
                }
            } catch (UnsupportedEncodingException e11) {
                throw new q(e11);
            }
        }
        int iA = fVar.a(fe.h.c(i15)) + aVar2.f28605b + aVar3.f28605b;
        int i28 = i15;
        while (true) {
            int i29 = 40;
            if (i28 > 40) {
                throw new q("Data too big");
            }
            fe.h hVarC = fe.h.c(i28);
            int i30 = hVarC.f21731d;
            a8.g gVar = hVarC.f21730c[t.f.d(i15)];
            int i31 = gVar.f295b;
            char c14 = c12;
            int i32 = i18;
            int i33 = 0;
            for (q3 q3Var : (q3[]) gVar.f296c) {
                i33 += q3Var.f11887b;
            }
            if (i30 - (i33 * i31) >= (iA + 7) / 8) {
                int iA2 = fVar.a(hVarC) + aVar2.f28605b + aVar3.f28605b;
                int i34 = i15;
                while (i34 <= i29) {
                    fe.h hVarC2 = fe.h.c(i34);
                    int i35 = hVarC2.f21731d;
                    a8.g[] gVarArr = hVarC2.f21730c;
                    a8.g gVar2 = gVarArr[t.f.d(i15)];
                    int i36 = gVar2.f295b;
                    int i37 = 0;
                    for (q3 q3Var2 : (q3[]) gVar2.f296c) {
                        i37 += q3Var2.f11887b;
                    }
                    if (i35 - (i37 * i36) >= (iA2 + 7) / 8) {
                        int i38 = hVarC2.f21731d;
                        od.a aVar4 = new od.a();
                        int i39 = aVar2.f28605b;
                        aVar4.d(i39);
                        for (int i40 = 0; i40 < i39; i40++) {
                            aVar4.b(aVar2.e(i40));
                        }
                        int iH = fVar == fVar2 ? aVar3.h() : str.length();
                        int iA3 = fVar.a(hVarC2);
                        int i41 = i15 << iA3;
                        if (iH >= i41) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(iH);
                            sb2.append(" is bigger than ");
                            sb2.append(i41 - 1);
                            throw new q(sb2.toString());
                        }
                        aVar4.c(iH, iA3);
                        int i42 = aVar3.f28605b;
                        aVar4.d(aVar4.f28605b + i42);
                        for (int i43 = 0; i43 < i42; i43++) {
                            aVar4.b(aVar3.e(i43));
                        }
                        a8.g gVar3 = gVarArr[t.f.d(i15)];
                        int i44 = gVar3.f295b;
                        q3[] q3VarArr = (q3[]) gVar3.f296c;
                        int i45 = 0;
                        for (q3 q3Var3 : q3VarArr) {
                            i45 += q3Var3.f11887b;
                        }
                        int i46 = i38 - (i45 * i44);
                        int i47 = i46 << 3;
                        if (aVar4.f28605b > i47) {
                            throw new q("data bits cannot fit in the QR Code" + aVar4.f28605b + " > " + i47);
                        }
                        for (int i48 = 0; i48 < 4 && aVar4.f28605b < i47; i48++) {
                            aVar4.b(false);
                        }
                        boolean z14 = false;
                        int i49 = aVar4.f28605b & 7;
                        if (i49 > 0) {
                            for (int i50 = i32; i49 < i50; i50 = 8) {
                                aVar4.b(z14);
                                i49++;
                                z14 = false;
                            }
                        }
                        int iH2 = i46 - aVar4.h();
                        for (int i51 = 0; i51 < iH2; i51++) {
                            aVar4.c((i51 & 1) == 0 ? 236 : 17, 8);
                        }
                        if (aVar4.f28605b != i47) {
                            throw new q("Bits size does not equal capacity");
                        }
                        int i52 = 0;
                        for (q3 q3Var4 : q3VarArr) {
                            i52 += q3Var4.f11887b;
                        }
                        if (aVar4.h() != i46) {
                            throw new q("Number of bits and data bytes does not match");
                        }
                        ArrayList arrayList = new ArrayList(i52);
                        int i53 = 0;
                        int i54 = 0;
                        int iMax = 0;
                        int iMax2 = 0;
                        while (i53 < i52) {
                            int i55 = i15;
                            int[] iArr2 = new int[i55];
                            int[] iArr3 = new int[i55];
                            if (i53 >= i52) {
                                throw new q("Block ID too large");
                            }
                            int i56 = i38 % i52;
                            int i57 = i52 - i56;
                            int i58 = i38 / i52;
                            int i59 = i58 + 1;
                            int i60 = i46 / i52;
                            int i61 = i60 + 1;
                            int i62 = i58 - i60;
                            int i63 = i59 - i61;
                            if (i62 != i63) {
                                throw new q("EC bytes mismatch");
                            }
                            if (i52 != i57 + i56) {
                                throw new q("RS blocks mismatch");
                            }
                            if (i38 != ((i61 + i63) * i56) + ((i60 + i62) * i57)) {
                                throw new q("Total bytes mismatch");
                            }
                            if (i53 < i57) {
                                c10 = 0;
                                iArr2[0] = i60;
                                iArr3[0] = i62;
                            } else {
                                c10 = 0;
                                iArr2[0] = i61;
                                iArr3[0] = i63;
                            }
                            int i64 = iArr2[c10];
                            byte[] bArr = new byte[i64];
                            int i65 = i54 << 3;
                            int i66 = 0;
                            while (i66 < i64) {
                                int i67 = i53;
                                int i68 = i52;
                                int[] iArr4 = iArr2;
                                int i69 = 0;
                                for (int i70 = 0; i70 < 8; i70++) {
                                    if (aVar4.e(i65)) {
                                        i69 |= 1 << (7 - i70);
                                    }
                                    i65++;
                                }
                                bArr[i66] = (byte) i69;
                                i66++;
                                i53 = i67;
                                i52 = i68;
                                iArr2 = iArr4;
                            }
                            int i71 = i53;
                            int i72 = i52;
                            int[] iArr5 = iArr2;
                            int i73 = iArr3[0];
                            int[] iArr6 = new int[i64 + i73];
                            for (int i74 = 0; i74 < i64; i74++) {
                                iArr6[i74] = bArr[i74] & 255;
                            }
                            j7 j7Var = new j7(qd.a.f30470l);
                            qd.a aVar5 = (qd.a) j7Var.f16542b;
                            if (i73 == 0) {
                                throw new IllegalArgumentException("No error correction bytes");
                            }
                            int length5 = iArr6.length - i73;
                            if (length5 <= 0) {
                                throw new IllegalArgumentException("No data bytes provided");
                            }
                            ArrayList arrayList2 = (ArrayList) j7Var.f16543c;
                            od.a aVar6 = aVar4;
                            if (i73 >= arrayList2.size()) {
                                qd.b bVarG = (qd.b) l.c.d(1, arrayList2);
                                int size = arrayList2.size();
                                while (size <= i73) {
                                    int i75 = size;
                                    bVarG = bVarG.g(new qd.b(aVar5, new int[]{1, aVar5.f30474a[(i75 - 1) + aVar5.f30480g]}));
                                    arrayList2.add(bVarG);
                                    size = i75 + 1;
                                    i38 = i38;
                                    hVarC2 = hVarC2;
                                }
                            }
                            int i76 = i38;
                            fe.h hVar = hVarC2;
                            qd.b bVar = (qd.b) arrayList2.get(i73);
                            int[] iArr7 = new int[length5];
                            int i77 = 0;
                            System.arraycopy(iArr6, 0, iArr7, 0, length5);
                            if (length5 == 0) {
                                throw new IllegalArgumentException();
                            }
                            if (length5 > 1 && iArr7[0] == 0) {
                                int i78 = 1;
                                while (i78 < length5 && iArr7[i78] == 0) {
                                    i78++;
                                }
                                if (i78 == length5) {
                                    iArr7 = new int[]{0};
                                } else {
                                    int i79 = length5 - i78;
                                    int[] iArr8 = new int[i79];
                                    System.arraycopy(iArr7, i78, iArr8, 0, i79);
                                    iArr7 = iArr8;
                                }
                            }
                            if (i73 < 0) {
                                throw new IllegalArgumentException();
                            }
                            int length6 = iArr7.length;
                            int[] iArr9 = new int[length6 + i73];
                            int i80 = 0;
                            while (i80 < length6) {
                                iArr9[i80] = aVar5.c(iArr7[i80], 1);
                                i80++;
                                i77 = i77;
                                iArr7 = iArr7;
                            }
                            int i81 = i77;
                            qd.b bVar2 = new qd.b(aVar5, iArr9);
                            if (!aVar5.equals(bVar.f30481a)) {
                                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                            }
                            if (bVar.e()) {
                                throw new IllegalArgumentException("Divide by 0");
                            }
                            qd.b bVarA = aVar5.f30476c;
                            int iB = aVar5.b(bVar.c(bVar.d()));
                            while (bVar2.d() >= bVar.d() && !bVar2.e()) {
                                int iD = bVar2.d() - bVar.d();
                                int iC = aVar5.c(bVar2.c(bVar2.d()), iB);
                                int i82 = iB;
                                qd.b bVarH = bVar.h(iD, iC);
                                bVarA = bVarA.a(aVar5.a(iD, iC));
                                bVar2 = bVar2.a(bVarH);
                                iB = i82;
                            }
                            int[] iArr10 = new qd.b[]{bVarA, bVar2}[1].f30482b;
                            int length7 = i73 - iArr10.length;
                            for (int i83 = i81; i83 < length7; i83++) {
                                iArr6[length5 + i83] = i81;
                            }
                            System.arraycopy(iArr10, i81, iArr6, length5 + length7, iArr10.length);
                            byte[] bArr2 = new byte[i73];
                            for (int i84 = 0; i84 < i73; i84++) {
                                bArr2[i84] = (byte) iArr6[i64 + i84];
                            }
                            arrayList.add(new he.a(bArr, bArr2));
                            iMax = Math.max(iMax, i64);
                            iMax2 = Math.max(iMax2, i73);
                            i54 += iArr5[0];
                            i53 = i71 + 1;
                            i52 = i72;
                            aVar4 = aVar6;
                            i38 = i76;
                            hVarC2 = hVar;
                            i15 = 1;
                        }
                        int i85 = i38;
                        fe.h hVar2 = hVarC2;
                        if (i46 != i54) {
                            throw new q("Data bytes does not match offset");
                        }
                        od.a aVar7 = new od.a();
                        for (int i86 = 0; i86 < iMax; i86++) {
                            int size2 = arrayList.size();
                            int i87 = 0;
                            while (i87 < size2) {
                                Object obj = arrayList.get(i87);
                                i87++;
                                byte[] bArr3 = ((he.a) obj).f23368a;
                                if (i86 < bArr3.length) {
                                    aVar7.c(bArr3[i86], 8);
                                }
                            }
                        }
                        for (int i88 = 0; i88 < iMax2; i88++) {
                            int size3 = arrayList.size();
                            int i89 = 0;
                            while (i89 < size3) {
                                Object obj2 = arrayList.get(i89);
                                i89++;
                                byte[] bArr4 = ((he.a) obj2).f23369b;
                                if (i88 < bArr4.length) {
                                    aVar7.c(bArr4[i88], 8);
                                }
                            }
                        }
                        if (i85 != aVar7.h()) {
                            StringBuilder sbD = x8.b.d("Interleaving error: ", i85, " and ");
                            sbD.append(aVar7.h());
                            sbD.append(" differ.");
                            throw new q(sbD.toString());
                        }
                        int i90 = (hVar2.f21728a * 4) + 17;
                        com.google.android.gms.internal.consent_sdk.a aVar8 = new com.google.android.gms.internal.consent_sdk.a(i90, i90);
                        int i91 = aVar8.f15880c;
                        int i92 = aVar8.f15879b;
                        int i93 = Integer.MAX_VALUE;
                        int i94 = -1;
                        int i95 = 0;
                        while (i95 < 8) {
                            he.b.b(aVar7, 1, hVar2, i95, aVar8);
                            int iA4 = he.b.a(aVar8, false) + he.b.a(aVar8, true);
                            byte[][] bArr5 = (byte[][]) aVar8.f15881d;
                            int i96 = 0;
                            for (int i97 = 0; i97 < i91 - 1; i97++) {
                                byte[] bArr6 = bArr5[i97];
                                int i98 = 0;
                                while (i98 < i92 - 1) {
                                    byte b11 = bArr6[i98];
                                    int i99 = i98 + 1;
                                    if (b11 == bArr6[i99]) {
                                        byte[] bArr7 = bArr5[i97 + 1];
                                        if (b11 == bArr7[i98] && b11 == bArr7[i99]) {
                                            i96++;
                                        }
                                    }
                                    i98 = i99;
                                }
                            }
                            int i100 = (i96 * 3) + iA4;
                            int i101 = 0;
                            int i102 = 0;
                            while (i101 < i91) {
                                int i103 = i102;
                                int i104 = 0;
                                while (i104 < i92) {
                                    byte[] bArr8 = bArr5[i101];
                                    int i105 = i104 + 6;
                                    if (i105 < i92) {
                                        i4 = i95;
                                        byte b12 = 1;
                                        if (bArr8[i104] == 1 && bArr8[i104 + 1] == 0 && bArr8[i104 + 2] == 1 && bArr8[i104 + 3] == 1 && bArr8[i104 + 4] == 1 && bArr8[i104 + 5] == 0 && bArr8[i105] == 1) {
                                            int iMax3 = Math.max(i104 - 4, 0);
                                            int iMin = Math.min(i104, bArr8.length);
                                            while (true) {
                                                if (iMax3 >= iMin) {
                                                    i10 = i104;
                                                    z10 = true;
                                                    break;
                                                }
                                                i10 = i104;
                                                if (bArr8[iMax3] == b12) {
                                                    z10 = false;
                                                    break;
                                                }
                                                iMax3++;
                                                i104 = i10;
                                                b12 = 1;
                                            }
                                            if (z10) {
                                                i103++;
                                            } else {
                                                int iMax4 = Math.max(i10 + 7, 0);
                                                int iMin2 = Math.min(i10 + 11, bArr8.length);
                                                while (true) {
                                                    if (iMax4 >= iMin2) {
                                                        z11 = true;
                                                        break;
                                                    }
                                                    if (bArr8[iMax4] == 1) {
                                                        z11 = false;
                                                        break;
                                                    }
                                                    iMax4++;
                                                }
                                                if (z11) {
                                                    i103++;
                                                }
                                            }
                                        }
                                        i11 = i101 + 6;
                                        if (i11 < i91) {
                                            byte b13 = 1;
                                            if (bArr5[i101][i10] != 1 && bArr5[i101 + 1][i10] == 0 && bArr5[i101 + 2][i10] == 1 && bArr5[i101 + 3][i10] == 1 && bArr5[i101 + 4][i10] == 1 && bArr5[i101 + 5][i10] == 0 && bArr5[i11][i10] == 1) {
                                                int iMax5 = Math.max(i101 - 4, 0);
                                                int iMin3 = Math.min(i101, bArr5.length);
                                                while (true) {
                                                    if (iMax5 >= iMin3) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                    if (bArr5[iMax5][i10] == b13) {
                                                        z2 = false;
                                                        break;
                                                    }
                                                    iMax5++;
                                                    b13 = 1;
                                                }
                                                if (!z2) {
                                                    int iMax6 = Math.max(i101 + 7, 0);
                                                    int iMin4 = Math.min(i101 + 11, bArr5.length);
                                                    while (true) {
                                                        if (iMax6 >= iMin4) {
                                                            z8 = true;
                                                            break;
                                                        }
                                                        if (bArr5[iMax6][i10] == 1) {
                                                            z8 = false;
                                                            break;
                                                        }
                                                        iMax6++;
                                                    }
                                                    if (z8) {
                                                    }
                                                }
                                                i103++;
                                            }
                                        }
                                        i104 = i10 + 1;
                                        i95 = i4;
                                    } else {
                                        i4 = i95;
                                    }
                                    i10 = i104;
                                    i11 = i101 + 6;
                                    if (i11 < i91) {
                                        byte b14 = 1;
                                        if (bArr5[i101][i10] != 1) {
                                        }
                                    }
                                    i104 = i10 + 1;
                                    i95 = i4;
                                }
                                i101++;
                                i102 = i103;
                            }
                            int i106 = i95;
                            int i107 = (i102 * 40) + i100;
                            int i108 = 0;
                            int i109 = 0;
                            while (i108 < i91) {
                                byte[] bArr9 = bArr5[i108];
                                int i110 = i109;
                                for (int i111 = 0; i111 < i92; i111++) {
                                    if (bArr9[i111] == 1) {
                                        i110++;
                                    }
                                }
                                i108++;
                                i109 = i110;
                            }
                            int i112 = i91 * i92;
                            int iAbs = (((Math.abs((i109 << 1) - i112) * 10) / i112) * 10) + i107;
                            if (iAbs < i93) {
                                i93 = iAbs;
                                i94 = i106;
                            }
                            i95 = i106 + 1;
                        }
                        he.b.b(aVar7, 1, hVar2, i94, aVar8);
                        int i113 = 4 << 1;
                        int i114 = i92 + i113;
                        int i115 = i113 + i91;
                        int iMax7 = Math.max(512, i114);
                        int iMax8 = Math.max(512, i115);
                        int iMin5 = Math.min(iMax7 / i114, iMax8 / i115);
                        int i116 = (iMax7 - (i92 * iMin5)) / 2;
                        od.b bVar3 = new od.b(iMax7, iMax8);
                        int i117 = (iMax8 - (i91 * iMin5)) / 2;
                        int i118 = 0;
                        while (i118 < i91) {
                            int i119 = i116;
                            int i120 = 0;
                            while (i120 < i92) {
                                if (aVar8.f(i120, i118) == 1) {
                                    bVar3.h(i119, i117, iMin5, iMin5);
                                }
                                i120++;
                                i119 += iMin5;
                            }
                            i118++;
                            i117 += iMin5;
                        }
                        return bVar3;
                    }
                    i34++;
                    i29 = 40;
                    i32 = 8;
                }
                throw new q("Data too big");
            }
            i28++;
            c12 = c14;
            i18 = 8;
        }
    }

    public boolean m(CharSequence charSequence) {
        return charSequence instanceof c3.b;
    }

    public Object n(int i4, String str, long j, long j10, boolean z2, af.v vVar) {
        e eVar = ug.p0.f33590a;
        return e0.P(bh.d.f2868b, new s3(i4, str, j, j10, z2, null), vVar);
    }

    @Override // jb.d
    public void a() {
    }

    @Override // jb.d
    public void i(long j, String str) {
    }
}
