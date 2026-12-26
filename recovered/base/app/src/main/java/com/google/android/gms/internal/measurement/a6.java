package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a6 implements Iterable, x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17044a;

    public a6(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f17044a = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x02ec A[PHI: r7
      0x02ec: PHI (r7v6 boolean) = (r7v13 boolean), (r7v14 boolean), (r7v17 boolean) binds: [B:100:0x02d8, B:101:0x02da, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        String str2;
        int i4;
        int i10;
        int i11;
        w7 w7Var2;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                throw new IllegalArgumentException(str.concat(" is not a String function"));
            }
        }
        int iHashCode = str.hashCode();
        String strZzc = "undefined";
        String str3 = this.f17044a;
        z = false;
        boolean z2 = false;
        switch (iHashCode) {
            case -1789698943:
                if (str.equals("hasOwnProperty")) {
                    qg.c("hasOwnProperty", 1, arrayList);
                    x5 x5VarE = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                    boolean zEquals = "length".equals(x5VarE.zzc());
                    z1 z1Var = x5.f17792u;
                    if (zEquals) {
                        return z1Var;
                    }
                    double dDoubleValue = x5VarE.zzd().doubleValue();
                    return (dDoubleValue != Math.floor(dDoubleValue) || (i4 = (int) dDoubleValue) < 0 || i4 >= str3.length()) ? x5.f17793v : z1Var;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1776922004:
                if (str.equals("toString")) {
                    qg.c("toString", 0, arrayList);
                    return this;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    qg.c("toLocaleLowerCase", 0, arrayList);
                    return new a6(str3.toLowerCase());
                }
                throw new IllegalArgumentException("Command not supported");
            case -1361633751:
                if (str.equals("charAt")) {
                    qg.g(1, "charAt", arrayList);
                    int iL = arrayList.isEmpty() ? 0 : (int) qg.l(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue());
                    return (iL < 0 || iL >= str3.length()) ? x5.f17794w : new a6(String.valueOf(str3.charAt(iL)));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                if (str.equals("concat")) {
                    if (!arrayList.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder(str3);
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            sb2.append(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(i12)).zzc());
                        }
                        return new a6(sb2.toString());
                    }
                    return this;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    qg.c("toLowerCase", 0, arrayList);
                    return new a6(str3.toLowerCase(Locale.ENGLISH));
                }
                throw new IllegalArgumentException("Command not supported");
            case -906336856:
                if (str.equals("search")) {
                    qg.g(1, "search", arrayList);
                    Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc()).matcher(str3);
                    return matcher.find() ? new k3(Double.valueOf(matcher.start())) : new k3(Double.valueOf(-1.0d));
                }
                throw new IllegalArgumentException("Command not supported");
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    qg.c("toLocaleUpperCase", 0, arrayList);
                    return new a6(str3.toUpperCase());
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    qg.g(2, "lastIndexOf", arrayList);
                    String strZzc2 = arrayList.size() > 0 ? ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc() : "undefined";
                    double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue();
                    return new k3(Double.valueOf(str3.lastIndexOf(strZzc2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : qg.l(dDoubleValue2)))));
                }
                throw new IllegalArgumentException("Command not supported");
            case -399551817:
                if (str.equals("toUpperCase")) {
                    qg.c("toUpperCase", 0, arrayList);
                    return new a6(str3.toUpperCase(Locale.ENGLISH));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3568674:
                if (str.equals(str2)) {
                    qg.c("toUpperCase", 0, arrayList);
                    return new a6(str3.trim());
                }
                throw new IllegalArgumentException("Command not supported");
            case 103668165:
                if (str.equals("match")) {
                    qg.g(1, "match", arrayList);
                    Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc()).matcher(str3);
                    return matcher2.find() ? new j1(Arrays.asList(new a6(matcher2.group()))) : x5.f17788q;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    qg.g(2, "slice", arrayList);
                    double dL = qg.l(!arrayList.isEmpty() ? ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue() : 0.0d);
                    double dMax = dL < 0.0d ? Math.max(((double) str3.length()) + dL, 0.0d) : Math.min(dL, str3.length());
                    double dL2 = qg.l(arrayList.size() > 1 ? ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue() : str3.length());
                    int i13 = (int) dMax;
                    return new a6(str3.substring(i13, Math.max(0, ((int) (dL2 < 0.0d ? Math.max(((double) str3.length()) + dL2, 0.0d) : Math.min(dL2, str3.length()))) - i13) + i13));
                }
                throw new IllegalArgumentException("Command not supported");
            case 109648666:
                if (str.equals("split")) {
                    qg.g(2, "split", arrayList);
                    if (str3.length() == 0) {
                        return new j1(Arrays.asList(this));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (arrayList.isEmpty()) {
                        arrayList2.add(this);
                    } else {
                        String strZzc3 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc();
                        long jK = arrayList.size() > 1 ? ((long) qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())) & 4294967295L : 2147483647L;
                        if (jK == 0) {
                            return new j1();
                        }
                        String[] strArrSplit = str3.split(Pattern.quote(strZzc3), ((int) jK) + 1);
                        int length = strArrSplit.length;
                        if (!strZzc3.isEmpty() || length <= 0) {
                            i10 = length;
                            i11 = z2;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i10 = length - 1;
                            i11 = zIsEmpty;
                            z2 = zIsEmpty;
                            if (!strArrSplit[i10].isEmpty()) {
                                i10 = length;
                                i11 = z2;
                            }
                        }
                        if (length > jK) {
                            i10--;
                        }
                        while (i11 < i10) {
                            arrayList2.add(new a6(strArrSplit[i11]));
                            i11++;
                        }
                    }
                    return new j1(arrayList2);
                }
                throw new IllegalArgumentException("Command not supported");
            case 530542161:
                if (str.equals("substring")) {
                    qg.g(2, "substring", arrayList);
                    int iL2 = !arrayList.isEmpty() ? (int) qg.l(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()) : 0;
                    int iL3 = arrayList.size() > 1 ? (int) qg.l(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue()) : str3.length();
                    int iMin = Math.min(Math.max(iL2, 0), str3.length());
                    int iMin2 = Math.min(Math.max(iL3, 0), str3.length());
                    return new a6(str3.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                }
                throw new IllegalArgumentException("Command not supported");
            case 1094496948:
                if (str.equals("replace")) {
                    qg.g(2, "replace", arrayList);
                    boolean zIsEmpty2 = arrayList.isEmpty();
                    x5 x5VarC = x5.f17787p;
                    if (!zIsEmpty2) {
                        strZzc = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc();
                        if (arrayList.size() > 1) {
                            x5VarC = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                        }
                    }
                    String str4 = strZzc;
                    int iIndexOf = str3.indexOf(str4);
                    if (iIndexOf >= 0) {
                        if (x5VarC instanceof l4) {
                            x5VarC = ((l4) x5VarC).c(w7Var, Arrays.asList(new a6(str4), new k3(Double.valueOf(iIndexOf)), this));
                        }
                        String strSubstring = str3.substring(0, iIndexOf);
                        String strZzc4 = x5VarC.zzc();
                        String strSubstring2 = str3.substring(str4.length() + iIndexOf);
                        return new a6(a4.a.j(new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strZzc4).length() + String.valueOf(strSubstring2).length()), strSubstring, strZzc4, strSubstring2));
                    }
                    return this;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    qg.g(2, "indexOf", arrayList);
                    if (arrayList.size() <= 0) {
                        w7Var2 = w7Var;
                    } else {
                        w7Var2 = w7Var;
                        strZzc = ((d6) w7Var2.f17752c).e(w7Var2, (x5) arrayList.get(0)).zzc();
                    }
                    return new k3(Double.valueOf(str3.indexOf(strZzc, (int) qg.l(arrayList.size() < 2 ? 0.0d : ((d6) w7Var2.f17752c).e(w7Var2, (x5) arrayList.get(1)).zzd().doubleValue()))));
                }
                throw new IllegalArgumentException("Command not supported");
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a6) {
            return this.f17044a.equals(((a6) obj).f17044a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17044a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        return new a6(this.f17044a);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new z5(this, 1);
    }

    public final String toString() {
        String str = this.f17044a;
        return a4.a.j(new StringBuilder(str.length() + 2), "\"", str, "\"");
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final String zzc() {
        return this.f17044a;
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Double zzd() {
        String str = this.f17044a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Boolean zze() {
        return Boolean.valueOf(!this.f17044a.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.x5
    public final Iterator zzf() {
        return new z5(this, 0);
    }
}
