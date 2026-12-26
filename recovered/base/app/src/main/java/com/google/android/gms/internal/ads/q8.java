package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q8 implements q7 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l7 f11948e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f11949a = new bn0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f11950b = new bn0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p8 f11951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Inflater f11952d;

    static {
        s61 s61Var = v61.f13811b;
        f11948e = new l7(r71.f12346e, -9223372036854775807L, -9223372036854775807L);
    }

    public q8(List list) {
        int i4;
        p8 p8Var = new p8();
        this.f11951c = p8Var;
        String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = zr0.f15760a;
        for (String str2 : strTrim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] strArrSplit = str2.substring(9).split(",", -1);
                p8Var.f11555f = new int[strArrSplit.length];
                for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                    int[] iArr = p8Var.f11555f;
                    try {
                        i4 = Integer.parseInt(strArrSplit[i10].trim(), 16);
                    } catch (RuntimeException e10) {
                        yv0.E("VobsubParser", "Parsing color failed", e10);
                        i4 = 0;
                    }
                    iArr[i10] = i4;
                }
            } else if (str2.startsWith("size: ")) {
                String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    StringBuilder sb2 = new StringBuilder(str2.length() + 36);
                    sb2.append("Ignoring malformed IDX size line: '");
                    sb2.append(str2);
                    sb2.append("'");
                    yv0.A("VobsubParser", sb2.toString());
                } else {
                    try {
                        p8Var.f11556g = Integer.parseInt(strArrSplit2[0]);
                        p8Var.f11557h = Integer.parseInt(strArrSplit2[1]);
                        p8Var.f11553d = true;
                    } catch (RuntimeException e11) {
                        yv0.E("VobsubParser", "Parsing IDX failed", e11);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:114:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:119:0x02db  */
    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x00c1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Switch 'out' block B:34:0x00ad for B:40:0x00c1 already processed. Defaulting to fallback option. */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.ads.p8] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.q7
    public final void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        l7 l7Var;
        long j;
        int i11;
        int[] iArr;
        ?? r19;
        ?? r110;
        ?? r7;
        long j10;
        f50 f50Var;
        long j11;
        r71 r71VarJ;
        long j12;
        long j13;
        long j14;
        Rect rect;
        bn0 bn0Var = this.f11949a;
        bn0Var.z(i4 + i10, bArr);
        bn0Var.E(i4);
        if (this.f11952d == null) {
            this.f11952d = new Inflater();
        }
        Inflater inflater = this.f11952d;
        bn0 bn0Var2 = this.f11950b;
        if (zr0.i(bn0Var, bn0Var2, inflater)) {
            bn0Var.z(bn0Var2.f6619c, bn0Var2.f6617a);
        }
        ?? r10 = this.f11951c;
        long j15 = -9223372036854775807L;
        r10.f11551b = -9223372036854775807L;
        r10.f11552c = -9223372036854775807L;
        int i12 = 0;
        r10.f11554e = false;
        r10.f11558i = null;
        r10.j = -1;
        r10.f11559k = -1;
        int iB = bn0Var.B();
        if (iB < 2 || bn0Var.L() != iB) {
            l7Var = f11948e;
        } else {
            int[] iArr2 = r10.f11550a;
            ?? r11 = 1;
            if (r10.f11555f == null) {
                yv0.A("VobsubParser", "Skipping SPU (no palette)");
            } else {
                if (r10.f11553d) {
                    int i13 = bn0Var.f6618b - 2;
                    bn0Var.E(bn0Var.L() + i13);
                    while (true) {
                        int i14 = 4;
                        if (bn0Var.B() < 4) {
                            i11 = i12;
                            j = j15;
                            iArr = iArr2;
                            r7 = i11;
                        } else {
                            int i15 = bn0Var.f6618b;
                            int iL = bn0Var.L() * UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
                            j = j15;
                            int iL2 = bn0Var.L() + i13;
                            ?? r12 = (iL2 == i15 || iL2 >= bn0Var.f6619c) ? i12 : r11;
                            int i16 = r12 != 0 ? iL2 : bn0Var.f6619c;
                            while (true) {
                                ?? r16 = r11;
                                while (true) {
                                    if (bn0Var.f6618b >= i16 && r16 != 0) {
                                        iArr2 = iArr2;
                                        long j16 = iL;
                                        int iK = bn0Var.K();
                                        i12 = i12;
                                        if (iK != 255) {
                                            switch (iK) {
                                                case 0:
                                                    r11 = 1;
                                                    r16 = 1;
                                                    break;
                                                case 1:
                                                    r10.f11551b = j16;
                                                    r11 = 1;
                                                    i14 = 4;
                                                    r16 = 1;
                                                    break;
                                                case 2:
                                                    r10.f11552c = j16;
                                                    r11 = 1;
                                                    i14 = 4;
                                                    r16 = 1;
                                                    break;
                                                case 3:
                                                    ?? r111 = r11;
                                                    if (bn0Var.B() >= 2) {
                                                        int iK2 = bn0Var.K();
                                                        int iK3 = bn0Var.K();
                                                        int[] iArr3 = r10.f11555f;
                                                        int i17 = iK2 >> 4;
                                                        if (i17 >= iArr3.length) {
                                                            i17 = i12;
                                                        }
                                                        iArr2[3] = iArr3[i17];
                                                        int i18 = iK2 & 15;
                                                        if (i18 >= iArr3.length) {
                                                            i18 = i12;
                                                        }
                                                        iArr2[2] = iArr3[i18];
                                                        int i19 = iK3 >> 4;
                                                        if (i19 >= iArr3.length) {
                                                            i19 = i12;
                                                        }
                                                        iArr2[r111 == true ? 1 : 0] = iArr3[i19];
                                                        int i20 = iK3 & 15;
                                                        if (i20 >= iArr3.length) {
                                                            i20 = i12;
                                                        }
                                                        iArr2[i12] = iArr3[i20];
                                                        r10.f11554e = r111;
                                                        r11 = 1;
                                                        i14 = 4;
                                                        r16 = 1;
                                                    } else {
                                                        yv0.A("VobsubParser", "Incomplete color command");
                                                        r110 = r111;
                                                        i12 = i12;
                                                        r16 = i12;
                                                        r11 = r110;
                                                        i14 = 4;
                                                    }
                                                    break;
                                                case 4:
                                                    ?? r112 = r11;
                                                    if (bn0Var.B() < 2) {
                                                        yv0.A("VobsubParser", "Incomplete alpha command");
                                                        r110 = r112;
                                                    } else if (r10.f11554e) {
                                                        int iK4 = bn0Var.K();
                                                        int iK5 = bn0Var.K();
                                                        iArr2[3] = (((iK4 >> 4) * 17) << 24) | (iArr2[3] & 16777215);
                                                        iArr2[2] = (iArr2[2] & 16777215) | (((iK4 & 15) * 17) << 24);
                                                        iArr2[r112 == true ? 1 : 0] = (iArr2[r112 == true ? 1 : 0] & 16777215) | (((iK5 >> 4) * 17) << 24);
                                                        iArr2[i12] = (iArr2[i12] & 16777215) | (((iK5 & 15) * 17) << 24);
                                                        r19 = r112;
                                                        i12 = i12;
                                                        ?? r13 = r19;
                                                        r16 = r13 == true ? 1 : 0;
                                                        r11 = r13;
                                                        i14 = 4;
                                                    } else {
                                                        yv0.A("VobsubParser", "Ignoring alpha command before color command");
                                                        r110 = r112;
                                                    }
                                                    i12 = i12;
                                                    r16 = i12;
                                                    r11 = r110;
                                                    i14 = 4;
                                                    break;
                                                case 5:
                                                    if (bn0Var.B() >= 6) {
                                                        int iK6 = bn0Var.K();
                                                        int iK7 = bn0Var.K();
                                                        int i21 = iK6 << i14;
                                                        int i22 = iK7 >> 4;
                                                        int iK8 = ((iK7 & 15) << 8) | bn0Var.K();
                                                        int iK9 = bn0Var.K();
                                                        int iK10 = bn0Var.K();
                                                        int i23 = iK9 << i14;
                                                        int i24 = iK10 >> 4;
                                                        int iK11 = (((iK10 & 15) << 8) | bn0Var.K()) + 1;
                                                        r19 = r11;
                                                        r10.f11558i = new Rect(i21 | i22, i23 | i24, iK8 + r11, iK11);
                                                        i12 = i12;
                                                        ?? r14 = r19;
                                                        r16 = r14 == true ? 1 : 0;
                                                        r11 = r14;
                                                        i14 = 4;
                                                    } else {
                                                        yv0.A("VobsubParser", "Incomplete area command");
                                                    }
                                                    break;
                                                case 6:
                                                    if (bn0Var.B() >= i14) {
                                                        r10.j = bn0Var.L();
                                                        r10.f11559k = bn0Var.L();
                                                        iArr2 = iArr2;
                                                        i12 = i12;
                                                    } else {
                                                        yv0.A("VobsubParser", "Incomplete offsets command");
                                                    }
                                                    break;
                                                default:
                                                    a4.a.s(new StringBuilder(String.valueOf(iK).length() + 22), "Unrecognized command: ", iK, "VobsubParser");
                                                    break;
                                            }
                                            if (bn0Var.f6618b >= i16) {
                                            }
                                        }
                                        iArr2 = iArr2;
                                        i12 = i12;
                                        r16 = i12;
                                    }
                                }
                            }
                            i11 = i12;
                            iArr = iArr2;
                            r7 = r12;
                            if (r12 != 0) {
                                bn0Var.E(iL2);
                                r7 = r12;
                            }
                        }
                        if (r7 != 0) {
                            j15 = j;
                            iArr2 = iArr;
                            i12 = i11;
                            r11 = 1;
                        }
                    }
                } else {
                    yv0.A("VobsubParser", "Skipping SPU (no plane)");
                }
                j10 = r10.f11552c;
                if (r10.f11555f != null || !r10.f11553d || !r10.f11554e || (rect = r10.f11558i) == null || r10.j == -1 || r10.f11559k == -1 || rect.width() < 2 || r10.f11558i.height() < 2) {
                    f50Var = null;
                } else {
                    Rect rect2 = r10.f11558i;
                    int[] iArr4 = new int[rect2.height() * rect2.width()];
                    gl0 gl0Var = new gl0();
                    bn0Var.E(r10.j);
                    gl0Var.a(bn0Var);
                    r10.a(gl0Var, true, rect2, iArr4);
                    bn0Var.E(r10.f11559k);
                    gl0Var.a(bn0Var);
                    r10.a(gl0Var, i11, rect2, iArr4);
                    f50Var = new f50(null, null, null, Bitmap.createBitmap(iArr4, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / r10.f11557h, 0, 0, rect2.left / r10.f11556g, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / r10.f11556g, rect2.height() / r10.f11557h, Integer.MIN_VALUE, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                }
                if (j10 != j) {
                    j12 = r10.f11551b;
                    if (j12 != j) {
                        j14 = r10.f11552c;
                        if (j14 > j12) {
                            j13 = j14 - j12;
                        } else {
                            j13 = r10.f11552c;
                        }
                    } else {
                        j13 = r10.f11552c;
                    }
                    j11 = j13;
                } else {
                    j11 = j;
                }
                if (f50Var != null) {
                    r71VarJ = v61.j(f50Var);
                } else {
                    r71VarJ = r71.f12346e;
                }
                l7Var = new l7(r71VarJ, r10.f11551b, j11);
            }
            i11 = 0;
            j = -9223372036854775807L;
            j10 = r10.f11552c;
            if (r10.f11555f != null) {
                f50Var = null;
            } else {
                f50Var = null;
            }
            if (j10 != j) {
                j12 = r10.f11551b;
                if (j12 != j) {
                    j14 = r10.f11552c;
                    if (j14 > j12) {
                        j13 = j14 - j12;
                    } else {
                        j13 = r10.f11552c;
                    }
                } else {
                    j13 = r10.f11552c;
                }
                j11 = j13;
            } else {
                j11 = j;
            }
            if (f50Var != null) {
                r71VarJ = v61.j(f50Var);
            } else {
                r71VarJ = r71.f12346e;
            }
            l7Var = new l7(r71VarJ, r10.f11551b, j11);
        }
        cVar.mo33zza(l7Var);
    }
}
