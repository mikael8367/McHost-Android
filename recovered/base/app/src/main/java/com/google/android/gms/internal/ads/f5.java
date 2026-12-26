package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f5 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v61 f7873c;

    public f5(String str, String str2, r71 r71Var) {
        super(str);
        iz.l(!r71Var.isEmpty());
        this.f7872b = str2;
        v61 v61VarN = v61.n(r71Var);
        this.f7873c = v61VarN;
    }

    public static ArrayList b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:96:0x01aa A[Catch: NumberFormatException | StringIndexOutOfBoundsException -> 0x023d, TryCatch #0 {NumberFormatException | StringIndexOutOfBoundsException -> 0x023d, blocks: (B:81:0x015a, B:94:0x01a1, B:96:0x01aa, B:97:0x01b4, B:18:0x004e, B:20:0x0057, B:21:0x0061, B:113:0x01f8), top: B:124:0x0010 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.m7
    public final void a(h6 h6Var) {
        Integer numValueOf;
        String str = this.f6140a;
        int iHashCode = str.hashCode();
        v61 v61Var = this.f7873c;
        try {
            switch (iHashCode) {
                case 82815:
                    if (!str.equals("TAL")) {
                    }
                    h6Var.f8551c = (CharSequence) v61Var.get(0);
                    break;
                case 82878:
                    if (!str.equals("TCM")) {
                    }
                    h6Var.f8566s = (CharSequence) v61Var.get(0);
                    break;
                case 82897:
                    if (!str.equals("TDA")) {
                    }
                    String str2 = (String) v61Var.get(0);
                    int i4 = Integer.parseInt(str2.substring(2, 4));
                    int i10 = Integer.parseInt(str2.substring(0, 2));
                    h6Var.f8560m = Integer.valueOf(i4);
                    h6Var.f8561n = Integer.valueOf(i10);
                    break;
                case 83253:
                    if (!str.equals("TP1")) {
                    }
                    h6Var.f8550b = (CharSequence) v61Var.get(0);
                    break;
                case 83254:
                    if (!str.equals("TP2")) {
                    }
                    h6Var.f8552d = (CharSequence) v61Var.get(0);
                    break;
                case 83255:
                    if (!str.equals("TP3")) {
                    }
                    h6Var.f8567t = (CharSequence) v61Var.get(0);
                    break;
                case 83341:
                    if (!str.equals("TRK")) {
                    }
                    String str3 = (String) v61Var.get(0);
                    String str4 = zr0.f15760a;
                    String[] strArrSplit = str3.split("/", -1);
                    int i11 = Integer.parseInt(strArrSplit[0]);
                    numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    h6Var.f8556h = Integer.valueOf(i11);
                    h6Var.f8557i = numValueOf;
                    break;
                case 83378:
                    if (!str.equals("TT2")) {
                    }
                    h6Var.f8549a = (CharSequence) v61Var.get(0);
                    break;
                case 83536:
                    if (!str.equals("TXT")) {
                    }
                    h6Var.f8565r = (CharSequence) v61Var.get(0);
                    break;
                case 83552:
                    if (!str.equals("TYE")) {
                    }
                    h6Var.f8559l = Integer.valueOf(Integer.parseInt((String) v61Var.get(0)));
                    break;
                case 2567331:
                    if (!str.equals("TALB")) {
                    }
                    h6Var.f8551c = (CharSequence) v61Var.get(0);
                    break;
                case 2569357:
                    if (!str.equals("TCOM")) {
                    }
                    h6Var.f8566s = (CharSequence) v61Var.get(0);
                    break;
                case 2569358:
                    if (str.equals("TCON")) {
                        Integer numW = bp1.W((String) v61Var.get(0));
                        if (numW != null) {
                            String strA = b5.a(numW.intValue());
                            if (strA != null) {
                                h6Var.f8571x = strA;
                            }
                        } else {
                            h6Var.f8571x = (CharSequence) v61Var.get(0);
                        }
                    }
                    break;
                case 2569891:
                    if (!str.equals("TDAT")) {
                    }
                    String str5 = (String) v61Var.get(0);
                    int i12 = Integer.parseInt(str5.substring(2, 4));
                    int i13 = Integer.parseInt(str5.substring(0, 2));
                    h6Var.f8560m = Integer.valueOf(i12);
                    h6Var.f8561n = Integer.valueOf(i13);
                    break;
                case 2570401:
                    if (str.equals("TDRC")) {
                        ArrayList arrayListB = b((String) v61Var.get(0));
                        int size = arrayListB.size();
                        if (size != 1) {
                            if (size != 2) {
                                if (size == 3) {
                                    h6Var.f8561n = (Integer) arrayListB.get(2);
                                }
                            }
                            h6Var.f8560m = (Integer) arrayListB.get(1);
                        }
                        h6Var.f8559l = (Integer) arrayListB.get(0);
                    }
                    break;
                case 2570410:
                    if (str.equals("TDRL")) {
                        ArrayList arrayListB2 = b((String) v61Var.get(0));
                        int size2 = arrayListB2.size();
                        if (size2 != 1) {
                            if (size2 != 2) {
                                if (size2 == 3) {
                                    h6Var.f8564q = (Integer) arrayListB2.get(2);
                                }
                            }
                            h6Var.f8563p = (Integer) arrayListB2.get(1);
                        }
                        h6Var.f8562o = (Integer) arrayListB2.get(0);
                    }
                    break;
                case 2571565:
                    if (!str.equals("TEXT")) {
                    }
                    h6Var.f8565r = (CharSequence) v61Var.get(0);
                    break;
                case 2575251:
                    if (!str.equals("TIT2")) {
                    }
                    h6Var.f8549a = (CharSequence) v61Var.get(0);
                    break;
                case 2581512:
                    if (!str.equals("TPE1")) {
                    }
                    h6Var.f8550b = (CharSequence) v61Var.get(0);
                    break;
                case 2581513:
                    if (!str.equals("TPE2")) {
                    }
                    h6Var.f8552d = (CharSequence) v61Var.get(0);
                    break;
                case 2581514:
                    if (!str.equals("TPE3")) {
                    }
                    h6Var.f8567t = (CharSequence) v61Var.get(0);
                    break;
                case 2581856:
                    if (str.equals("TPOS")) {
                        String str6 = (String) v61Var.get(0);
                        String str7 = zr0.f15760a;
                        String[] strArrSplit2 = str6.split("/", -1);
                        int i14 = Integer.parseInt(strArrSplit2[0]);
                        numValueOf = strArrSplit2.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit2[1])) : null;
                        h6Var.f8569v = Integer.valueOf(i14);
                        h6Var.f8570w = numValueOf;
                    }
                    break;
                case 2583398:
                    if (!str.equals("TRCK")) {
                    }
                    String str8 = (String) v61Var.get(0);
                    String str9 = zr0.f15760a;
                    String[] strArrSplit3 = str8.split("/", -1);
                    int i15 = Integer.parseInt(strArrSplit3[0]);
                    if (strArrSplit3.length > 1) {
                    }
                    h6Var.f8556h = Integer.valueOf(i15);
                    h6Var.f8557i = numValueOf;
                    break;
                case 2584864:
                    if (str.equals("TSST")) {
                        h6Var.f8568u = (CharSequence) v61Var.get(0);
                    }
                    break;
                case 2590194:
                    if (!str.equals("TYER")) {
                    }
                    h6Var.f8559l = Integer.valueOf(Integer.parseInt((String) v61Var.get(0)));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f5.class == obj.getClass()) {
            f5 f5Var = (f5) obj;
            if (Objects.equals(this.f6140a, f5Var.f6140a) && Objects.equals(this.f7872b, f5Var.f7872b) && this.f7873c.equals(f5Var.f7873c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f6140a.hashCode() + 527;
        String str = this.f7872b;
        return this.f7873c.hashCode() + (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.a5
    public final String toString() {
        String strValueOf = String.valueOf(this.f7873c);
        String str = this.f6140a;
        int length = String.valueOf(str).length();
        String str2 = this.f7872b;
        StringBuilder sb2 = new StringBuilder(length + 14 + String.valueOf(str2).length() + 9 + strValueOf.length());
        a4.a.u(sb2, str, ": description=", str2, ": values=");
        sb2.append(strValueOf);
        return sb2.toString();
    }
}
