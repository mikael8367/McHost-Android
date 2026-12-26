package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k5 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9685b;

    public k5(String str, String str2) {
        this.f9684a = r41.u(str);
        this.f9685b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.m7
    public final void a(h6 h6Var) {
        Integer numW;
        Integer numW2;
        Integer numW3;
        Integer numW4;
        String str = this.f9684a;
        int iHashCode = str.hashCode();
        String str2 = this.f9685b;
        switch (iHashCode) {
            case -1935137620:
                if (str.equals("TOTALTRACKS") && (numW = bp1.W(str2)) != null) {
                    h6Var.f8557i = numW;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS") && (numW2 = bp1.W(str2)) != null) {
                    h6Var.f8570w = numW2;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER") && (numW3 = bp1.W(str2)) != null) {
                    h6Var.f8556h = numW3;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    h6Var.f8551c = str2;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    h6Var.f8571x = str2;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    h6Var.f8549a = str2;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    h6Var.f8553e = str2;
                }
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    h6Var.f8568u = str2;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER") && (numW4 = bp1.W(str2)) != null) {
                    h6Var.f8569v = numW4;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    h6Var.f8552d = str2;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    h6Var.f8550b = str2;
                }
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k5.class == obj.getClass()) {
            k5 k5Var = (k5) obj;
            if (this.f9684a.equals(k5Var.f9684a) && this.f9685b.equals(k5Var.f9685b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9685b.hashCode() + ((this.f9684a.hashCode() + 527) * 31);
    }

    public final String toString() {
        String str = this.f9684a;
        int length = String.valueOf(str).length();
        String str2 = this.f9685b;
        return s.f0.q(new StringBuilder(length + 5 + String.valueOf(str2).length()), "VC: ", str, "=", str2);
    }
}
