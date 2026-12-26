package com.google.android.gms.internal.ads;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m8 f8944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f8945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8947i;
    public final i8 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f8948k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f8949l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f8950m;

    public i8(String str, String str2, long j, long j10, m8 m8Var, String[] strArr, String str3, String str4, i8 i8Var) {
        this.f8939a = str;
        this.f8940b = str2;
        this.f8947i = str4;
        this.f8944f = m8Var;
        this.f8945g = strArr;
        this.f8941c = str2 != null;
        this.f8942d = j;
        this.f8943e = j10;
        str3.getClass();
        this.f8946h = str3;
        this.j = i8Var;
        this.f8948k = new HashMap();
        this.f8949l = new HashMap();
    }

    public static i8 a(String str) {
        return new i8(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static i8 b(String str, long j, long j10, m8 m8Var, String[] strArr, String str2, String str3, i8 i8Var) {
        return new i8(str, null, j, j10, m8Var, strArr, str2, str3, i8Var);
    }

    public static SpannableStringBuilder i(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            b50 b50Var = new b50();
            b50Var.f6464a = new SpannableStringBuilder();
            b50Var.f6465b = null;
            treeMap.put(str, b50Var);
        }
        CharSequence charSequence = ((b50) treeMap.get(str)).f6464a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final boolean c(long j) {
        long j10 = this.f8942d;
        long j11 = this.f8943e;
        if (j10 == -9223372036854775807L) {
            if (j11 == -9223372036854775807L) {
                return true;
            }
            j10 = -9223372036854775807L;
        }
        if (j10 <= j && j11 == -9223372036854775807L) {
            return true;
        }
        if (j10 != -9223372036854775807L || j >= j11) {
            return j10 <= j && j < j11;
        }
        return true;
    }

    public final i8 d(int i4) {
        ArrayList arrayList = this.f8950m;
        if (arrayList != null) {
            return (i8) arrayList.get(i4);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int e() {
        ArrayList arrayList = this.f8950m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void f(TreeSet treeSet, boolean z2) {
        String str = this.f8939a;
        boolean zEquals = "p".equals(str);
        if (z2 || zEquals || ("div".equals(str) && this.f8947i != null)) {
            long j = this.f8942d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j10 = this.f8943e;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
        }
        if (this.f8950m != null) {
            for (int i4 = 0; i4 < this.f8950m.size(); i4++) {
                i8 i8Var = (i8) this.f8950m.get(i4);
                boolean z8 = true;
                if (!z2 && !zEquals) {
                    z8 = false;
                }
                i8Var.f(treeSet, z8);
            }
        }
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f8946h;
        boolean zEquals = "".equals(str3);
        boolean zC = c(j);
        if (true != zEquals) {
            str = str3;
        }
        if (zC && "div".equals(this.f8939a) && (str2 = this.f8947i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i4 = 0; i4 < e(); i4++) {
            d(i4).g(j, str, arrayList);
        }
    }

    public final void h(long j, boolean z2, String str, TreeMap treeMap) {
        HashMap map = this.f8948k;
        map.clear();
        HashMap map2 = this.f8949l;
        map2.clear();
        String str2 = this.f8939a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f8946h;
        String str4 = true != "".equals(str3) ? str3 : str;
        if (this.f8941c && z2) {
            SpannableStringBuilder spannableStringBuilderI = i(str4, treeMap);
            String str5 = this.f8940b;
            str5.getClass();
            spannableStringBuilderI.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z2) {
            i(str4, treeMap).append('\n');
            return;
        }
        if (c(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((b50) entry.getValue()).f6464a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i4 = 0; i4 < e(); i4++) {
                d(i4).h(j, z2 || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderI2 = i(str4, treeMap);
                int length = spannableStringBuilderI2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (spannableStringBuilderI2.charAt(length) == ' ');
                if (length >= 0 && spannableStringBuilderI2.charAt(length) != '\n') {
                    spannableStringBuilderI2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((b50) entry2.getValue()).f6464a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0211  */
    /* JADX WARN: Code duplicated, block: B:142:0x021f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0222  */
    /* JADX WARN: Code duplicated, block: B:146:0x0225  */
    /* JADX WARN: Code duplicated, block: B:148:0x022c  */
    /* JADX WARN: Code duplicated, block: B:150:0x023a  */
    /* JADX WARN: Code duplicated, block: B:162:0x026c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0286  */
    /* JADX WARN: Code duplicated, block: B:166:0x0295  */
    /* JADX WARN: Code duplicated, block: B:169:0x02af  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    public final void j(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        int i4;
        i8 i8Var;
        int i10;
        int i11;
        int i12;
        m8 m8VarF;
        int i13;
        float f10;
        Iterator it;
        float f11;
        int i14;
        float f12;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        float sizeChange;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        RelativeSizeSpan relativeSizeSpan;
        float f13;
        int i15;
        int i16;
        int i17;
        int i18;
        Map map3 = map;
        if (c(j)) {
            String str2 = this.f8946h;
            int i19 = 1;
            String str3 = true != "".equals(str2) ? str2 : str;
            Iterator it2 = this.f8949l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.f8948k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    b50 b50Var = (b50) treeMap.get(str4);
                    b50Var.getClass();
                    l8 l8Var = (l8) map2.get(str3);
                    l8Var.getClass();
                    int i20 = l8Var.j;
                    m8 m8VarF2 = tt.f(this.f8944f, this.f8945g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) b50Var.f6464a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        b50Var.f6464a = spannableStringBuilder;
                        b50Var.f6465b = null;
                    }
                    if (m8VarF2 != null) {
                        int i21 = m8VarF2.f10493h;
                        int i22 = -1;
                        if (((i21 == -1 && m8VarF2.f10494i == -1) ? -1 : (i21 == i19 ? i19 : 0) | (m8VarF2.f10494i == i19 ? 2 : 0)) != -1) {
                            int i23 = m8VarF2.f10493h;
                            if (i23 != -1) {
                                if (i23 == i19) {
                                    i16 = i19;
                                } else {
                                    i16 = 0;
                                }
                                if (m8VarF2.f10494i == i19) {
                                    i17 = 2;
                                } else {
                                    i17 = 0;
                                }
                                i18 = i16 | i17;
                            } else if (m8VarF2.f10494i == -1) {
                                i18 = -1;
                                i19 = 1;
                            } else {
                                i19 = 1;
                                if (i23 == i19) {
                                    i16 = i19;
                                } else {
                                    i16 = 0;
                                }
                                if (m8VarF2.f10494i == i19) {
                                    i17 = 2;
                                } else {
                                    i17 = 0;
                                }
                                i18 = i16 | i17;
                            }
                            StyleSpan styleSpan = new StyleSpan(i18);
                            i4 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i4 = 33;
                        }
                        if (m8VarF2.f10491f == i19) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i4);
                        }
                        if (m8VarF2.f10492g == i19) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i4);
                        }
                        if (m8VarF2.f10488c) {
                            if (!m8VarF2.f10488c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            r41.k(spannableStringBuilder, new ForegroundColorSpan(m8VarF2.f10487b), iIntValue, iIntValue2);
                        }
                        if (m8VarF2.f10490e) {
                            if (!m8VarF2.f10490e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            r41.k(spannableStringBuilder, new BackgroundColorSpan(m8VarF2.f10489d), iIntValue, iIntValue2);
                        }
                        if (m8VarF2.f10486a != null) {
                            r41.k(spannableStringBuilder, new TypefaceSpan(m8VarF2.f10486a), iIntValue, iIntValue2);
                        }
                        h8 h8Var = m8VarF2.f10502r;
                        if (h8Var != null) {
                            int i24 = h8Var.f8594a;
                            if (i24 == -1) {
                                i24 = (i20 == 2 || i20 == 1) ? 3 : 1;
                                i15 = 1;
                            } else {
                                i15 = h8Var.f8595b;
                            }
                            int i25 = h8Var.f8596c;
                            if (i25 == -2) {
                                i25 = 1;
                            }
                            r41.k(spannableStringBuilder, new v70(i24, i15, i25), iIntValue, iIntValue2);
                        } else {
                            i22 = -1;
                        }
                        int i26 = m8VarF2.f10497m;
                        if (i26 == 2) {
                            i8 i8Var2 = this.j;
                            while (true) {
                                if (i8Var2 == null) {
                                    i8Var2 = null;
                                    break;
                                }
                                m8 m8VarF3 = tt.f(i8Var2.f8944f, i8Var2.f8945g, map3);
                                if (m8VarF3 != null && m8VarF3.f10497m == 1) {
                                    break;
                                } else {
                                    i8Var2 = i8Var2.j;
                                }
                            }
                            if (i8Var2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(i8Var2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        i8Var = null;
                                        break;
                                    }
                                    i8 i8Var3 = (i8) arrayDeque.pop();
                                    m8 m8VarF4 = tt.f(i8Var3.f8944f, i8Var3.f8945g, map3);
                                    if (m8VarF4 != null && m8VarF4.f10497m == 3) {
                                        i8Var = i8Var3;
                                        break;
                                    }
                                    for (int iE = i8Var3.e() - 1; iE >= 0; iE--) {
                                        arrayDeque.push(i8Var3.d(iE));
                                    }
                                }
                                if (i8Var != null) {
                                    if (i8Var.e() == 1) {
                                        i10 = 0;
                                        if (i8Var.d(0).f8940b != null) {
                                            String str5 = i8Var.d(0).f8940b;
                                            String str6 = zr0.f15760a;
                                            m8 m8VarF5 = tt.f(i8Var.f8944f, i8Var.f8945g, map3);
                                            if (m8VarF5 != null) {
                                                i11 = m8VarF5.f10498n;
                                                i12 = i22;
                                            } else {
                                                i11 = i22;
                                                i12 = i11;
                                            }
                                            if (i11 == i12 && (m8VarF = tt.f(i8Var2.f8944f, i8Var2.f8945g, map3)) != null) {
                                                i11 = m8VarF.f10498n;
                                            }
                                            spannableStringBuilder.setSpan(new w60(str5, i11), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i10 = 0;
                                    }
                                    yv0.y("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                            }
                            if (m8VarF2.f10501q == 1) {
                                r41.k(spannableStringBuilder, new n60(), iIntValue, iIntValue2);
                            }
                            i13 = m8VarF2.j;
                            f10 = 100.0f;
                            if (i13 != 1) {
                                if (i13 != 2) {
                                    it = it2;
                                    f11 = 100.0f;
                                    r41.k(spannableStringBuilder, new RelativeSizeSpan(m8VarF2.f10495k), iIntValue, iIntValue2);
                                } else if (i13 != 3) {
                                    it = it2;
                                    f11 = 100.0f;
                                } else {
                                    sizeChange = m8VarF2.f10495k / 100.0f;
                                    relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                    length = relativeSizeSpanArr.length;
                                    while (i10 < length) {
                                        float f14 = f10;
                                        relativeSizeSpan = relativeSizeSpanArr[i10];
                                        Iterator it3 = it2;
                                        if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                            sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                        }
                                        if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue || spannableStringBuilder.getSpanEnd(relativeSizeSpan) != iIntValue2) {
                                            f13 = sizeChange;
                                        } else {
                                            f13 = sizeChange;
                                            if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                                spannableStringBuilder.removeSpan(relativeSizeSpan);
                                            }
                                        }
                                        i10++;
                                        f10 = f14;
                                        it2 = it3;
                                        sizeChange = f13;
                                    }
                                    it = it2;
                                    f11 = f10;
                                    spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                                }
                                i14 = 1;
                            } else {
                                it = it2;
                                f11 = 100.0f;
                                i14 = 1;
                                r41.k(spannableStringBuilder, new AbsoluteSizeSpan((int) m8VarF2.f10495k, true), iIntValue, iIntValue2);
                            }
                            if ("p".equals(this.f8939a)) {
                                f12 = m8VarF2.f10503s;
                                if (f12 != Float.MAX_VALUE) {
                                    b50Var.f6477o = (f12 * (-90.0f)) / f11;
                                }
                                alignment = m8VarF2.f10499o;
                                if (alignment != null) {
                                    b50Var.f6466c = alignment;
                                }
                                alignment2 = m8VarF2.f10500p;
                                if (alignment2 != null) {
                                    b50Var.f6467d = alignment2;
                                }
                            }
                            i19 = i14;
                            it2 = it;
                        } else if (i26 == 3 || i26 == 4) {
                            spannableStringBuilder.setSpan(new g8(), iIntValue, iIntValue2, 33);
                        }
                        i10 = 0;
                        if (m8VarF2.f10501q == 1) {
                            r41.k(spannableStringBuilder, new n60(), iIntValue, iIntValue2);
                        }
                        i13 = m8VarF2.j;
                        f10 = 100.0f;
                        if (i13 != 1) {
                            if (i13 != 2) {
                                it = it2;
                                f11 = 100.0f;
                                r41.k(spannableStringBuilder, new RelativeSizeSpan(m8VarF2.f10495k), iIntValue, iIntValue2);
                            } else if (i13 != 3) {
                                it = it2;
                                f11 = 100.0f;
                            } else {
                                sizeChange = m8VarF2.f10495k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                while (i10 < length) {
                                    float f15 = f10;
                                    relativeSizeSpan = relativeSizeSpanArr[i10];
                                    Iterator it4 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue) {
                                        f13 = sizeChange;
                                    } else {
                                        f13 = sizeChange;
                                    }
                                    i10++;
                                    f10 = f15;
                                    it2 = it4;
                                    sizeChange = f13;
                                }
                                it = it2;
                                f11 = f10;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            i14 = 1;
                        } else {
                            it = it2;
                            f11 = 100.0f;
                            i14 = 1;
                            r41.k(spannableStringBuilder, new AbsoluteSizeSpan((int) m8VarF2.f10495k, true), iIntValue, iIntValue2);
                        }
                        if ("p".equals(this.f8939a)) {
                            f12 = m8VarF2.f10503s;
                            if (f12 != Float.MAX_VALUE) {
                                b50Var.f6477o = (f12 * (-90.0f)) / f11;
                            }
                            alignment = m8VarF2.f10499o;
                            if (alignment != null) {
                                b50Var.f6466c = alignment;
                            }
                            alignment2 = m8VarF2.f10500p;
                            if (alignment2 != null) {
                                b50Var.f6467d = alignment2;
                            }
                        }
                        i19 = i14;
                        it2 = it;
                    } else {
                        continue;
                    }
                }
            }
            int i27 = 0;
            while (i27 < e()) {
                d(i27).j(j, map3, map2, str3, treeMap);
                i27++;
                map3 = map;
            }
        }
    }
}
