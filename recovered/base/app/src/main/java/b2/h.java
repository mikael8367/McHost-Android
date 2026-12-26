package b2;

import android.text.Layout;
import android.text.TextUtils;
import cf.th;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Layout f1865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f1868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f1869e;

    public h(Layout layout) {
        this.f1865a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iP0 = sg.k.p0(this.f1865a.getText(), '\n', length, 4);
            length = iP0 < 0 ? this.f1865a.getText().length() : iP0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f1865a.getText().length());
        this.f1866b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(null);
        }
        this.f1867c = arrayList2;
        this.f1868d = new boolean[this.f1866b.size()];
        this.f1866b.size();
    }

    public final float a(int i4, boolean z2) {
        Layout layout = this.f1865a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i4));
        if (i4 > lineEnd) {
            i4 = lineEnd;
        }
        return z2 ? layout.getPrimaryHorizontal(i4) : layout.getSecondaryHorizontal(i4);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    public final float b(int i4, boolean z2, boolean z8) {
        boolean z10;
        int i10;
        Bidi bidi;
        Bidi bidi2;
        char[] cArr;
        boolean z11;
        int iC = i4;
        if (!z8) {
            return a(i4, z2);
        }
        Layout layout = this.f1865a;
        int iB = q.b(layout, iC, z8);
        int lineStart = layout.getLineStart(iB);
        int lineEnd = layout.getLineEnd(iB);
        if (iC != lineStart && iC != lineEnd) {
            return a(i4, z2);
        }
        if (iC == 0 || iC == layout.getText().length()) {
            return a(i4, z2);
        }
        Integer numValueOf = Integer.valueOf(iC);
        ArrayList arrayList = this.f1866b;
        int iF = th.f(arrayList, numValueOf);
        int i11 = iF < 0 ? -(iF + 1) : iF + 1;
        if (z8 && i11 > 0) {
            int i12 = i11 - 1;
            if (iC == ((Number) arrayList.get(i12)).intValue()) {
                i11 = i12;
            }
        }
        boolean z12 = layout.getParagraphDirection(layout.getLineForOffset(i11 == 0 ? 0 : ((Number) arrayList.get(i11 + (-1))).intValue())) == -1;
        int iC2 = c(lineEnd, lineStart);
        int iIntValue = i11 == 0 ? 0 : ((Number) arrayList.get(i11 - 1)).intValue();
        int i13 = lineStart - iIntValue;
        int i14 = iC2 - iIntValue;
        boolean[] zArr = this.f1868d;
        boolean z13 = zArr[i11];
        ArrayList arrayList2 = this.f1867c;
        if (z13) {
            bidi2 = (Bidi) arrayList2.get(i11);
            i10 = -1;
        } else {
            int iIntValue2 = i11 == 0 ? 0 : ((Number) arrayList.get(i11 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i11)).intValue();
            int i15 = iIntValue3 - iIntValue2;
            char[] cArr2 = this.f1869e;
            if (cArr2 == null || cArr2.length < i15) {
                cArr2 = new char[i15];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i15)) {
                i10 = -1;
                Bidi bidi3 = new Bidi(cArr2, 0, null, 0, i15, layout.getParagraphDirection(layout.getLineForOffset(i11 == 0 ? 0 : ((Number) arrayList.get(i11 + (-1))).intValue())) == -1 ? 1 : 0);
                z10 = true;
                if (bidi3.getRunCount() != 1) {
                    bidi = bidi3;
                }
                arrayList2.set(i11, bidi);
                zArr[i11] = z10;
                if (bidi != null) {
                    cArr = this.f1869e;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.f1869e = cArr2;
                bidi2 = bidi;
            } else {
                z10 = true;
                i10 = -1;
            }
            bidi = null;
            arrayList2.set(i11, bidi);
            zArr[i11] = z10;
            if (bidi != null) {
                cArr = this.f1869e;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.f1869e = cArr2;
            bidi2 = bidi;
        }
        Bidi bidiCreateLineBidi = bidi2 != null ? bidi2.createLineBidi(i13, i14) : null;
        if (bidiCreateLineBidi == null) {
            z11 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                g[] gVarArr = new g[runCount];
                for (int i16 = 0; i16 < runCount; i16++) {
                    gVarArr[i16] = new g(bidiCreateLineBidi.getRunStart(i16) + lineStart, bidiCreateLineBidi.getRunLimit(i16) + lineStart, bidiCreateLineBidi.getRunLevel(i16) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i17 = 0; i17 < runCount2; i17++) {
                    bArr[i17] = (byte) bidiCreateLineBidi.getRunLevel(i17);
                }
                Bidi.reorderVisually(bArr, 0, gVarArr, 0, runCount);
                if (iC == lineStart) {
                    int i18 = 0;
                    while (true) {
                        if (i18 >= runCount) {
                            i18 = i10;
                            break;
                        }
                        if (gVarArr[i18].f1862a == iC) {
                            break;
                        }
                        i18++;
                    }
                    g gVar = gVarArr[i18];
                    if (z2 || z12 == gVar.f1864c) {
                        z12 = !z12;
                    }
                    if (i18 == 0 && z12) {
                        return layout.getLineLeft(iB);
                    }
                    if (i18 != runCount - 1 || z12) {
                        return z12 ? layout.getPrimaryHorizontal(gVarArr[i18 - 1].f1862a) : layout.getPrimaryHorizontal(gVarArr[i18 + 1].f1862a);
                    }
                    return layout.getLineRight(iB);
                }
                if (iC > iC2) {
                    iC = c(iC, lineStart);
                }
                int i19 = 0;
                while (true) {
                    if (i19 >= runCount) {
                        i19 = i10;
                        break;
                    }
                    if (gVarArr[i19].f1863b == iC) {
                        break;
                    }
                    i19++;
                }
                g gVar2 = gVarArr[i19];
                if (!z2 && z12 != gVar2.f1864c) {
                    z12 = !z12;
                }
                if (i19 == 0 && z12) {
                    return layout.getLineLeft(iB);
                }
                if (i19 != runCount - 1 || z12) {
                    return z12 ? layout.getPrimaryHorizontal(gVarArr[i19 - 1].f1863b) : layout.getPrimaryHorizontal(gVarArr[i19 + 1].f1863b);
                }
                return layout.getLineRight(iB);
            }
            z11 = true;
        }
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
        if (z2 || z12 == zIsRtlCharAt) {
            z12 = !z12 ? z11 : false;
        }
        return iC == lineStart ? z12 : !z12 ? z11 : false ? layout.getLineLeft(iB) : layout.getLineRight(iB);
    }

    public final int c(int i4, int i10) {
        while (i4 > i10) {
            char cCharAt = this.f1865a.getText().charAt(i4 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((kotlin.jvm.internal.m.g(cCharAt, 8192) < 0 || kotlin.jvm.internal.m.g(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i4;
            }
            i4--;
        }
        return i4;
    }
}
