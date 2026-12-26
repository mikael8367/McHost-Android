package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oa extends x8.a implements Comparable {
    public static final Parcelable.Creator<oa> CREATOR = new e7(6);
    public final int C;
    public final int D;
    public final int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f17515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f17517f;

    public oa(String str, long j, boolean z2, double d10, String str2, byte[] bArr, int i4, int i10, int i11) {
        this.f17512a = str;
        this.f17513b = j;
        this.f17514c = z2;
        this.f17515d = d10;
        this.f17516e = str2;
        this.f17517f = bArr;
        this.C = i4;
        this.D = i10;
        this.E = i11;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00a5 A[RETURN] */
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i4;
        oa oaVar = (oa) obj;
        int iCompareTo = this.f17512a.compareTo(oaVar.f17512a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i10 = oaVar.C;
        int i11 = this.C;
        if (i11 < i10) {
            i4 = -1;
        } else {
            i4 = i11 != i10 ? 1 : 0;
        }
        if (i4 != 0) {
            return i4;
        }
        if (i11 == 1) {
            long j = this.f17513b;
            long j10 = oaVar.f17513b;
            if (j >= j10) {
                if (j == j10) {
                    return 0;
                }
                return 1;
            }
            return -1;
        }
        if (i11 == 2) {
            boolean z2 = oaVar.f17514c;
            boolean z8 = this.f17514c;
            if (z8 != z2) {
                if (z8) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        if (i11 == 3) {
            return Double.compare(this.f17515d, oaVar.f17515d);
        }
        if (i11 == 4) {
            String str = oaVar.f17516e;
            String str2 = this.f17516e;
            if (str2 != str) {
                if (str2 != null) {
                    if (str != null) {
                        return str2.compareTo(str);
                    }
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        if (i11 != 5) {
            throw new AssertionError(s.f0.m(i11, "Invalid enum value: ", new StringBuilder(String.valueOf(i11).length() + 20)));
        }
        byte[] bArr = oaVar.f17517f;
        byte[] bArr2 = this.f17517f;
        if (bArr2 != bArr) {
            if (bArr2 != null) {
                if (bArr != null) {
                    int i12 = 0;
                    while (true) {
                        int length = bArr.length;
                        int length2 = bArr2.length;
                        if (i12 >= Math.min(length2, length)) {
                            if (length2 < length) {
                                return -1;
                            }
                            return length2 != length ? 1 : 0;
                        }
                        int i13 = bArr2[i12] - bArr[i12];
                        if (i13 != 0) {
                            return i13;
                        }
                        i12++;
                    }
                }
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public final void e(StringBuilder sb2) {
        sb2.append("Flag(");
        String str = this.f17512a;
        sb2.append(str);
        sb2.append(", ");
        int i4 = this.C;
        if (i4 == 1) {
            sb2.append(this.f17513b);
        } else if (i4 == 2) {
            sb2.append(this.f17514c);
        } else if (i4 == 3) {
            sb2.append(this.f17515d);
        } else if (i4 == 4) {
            sb2.append("'");
            String str2 = this.f17516e;
            w8.z.h(str2);
            sb2.append(str2);
            sb2.append("'");
        } else {
            if (i4 != 5) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i4).length());
                sb3.append("Invalid type: ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(i4);
                throw new AssertionError(sb3.toString());
            }
            sb2.append("'");
            byte[] bArr = this.f17517f;
            w8.z.h(bArr);
            sb2.append(Base64.encodeToString(bArr, 3));
            sb2.append("'");
        }
        sb2.append(", ");
        sb2.append(i4);
        sb2.append(", ");
        sb2.append(this.D);
        sb2.append(", ");
        sb2.append(this.E);
        sb2.append(")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oa) {
            oa oaVar = (oa) obj;
            if (b1.b(this.f17512a, oaVar.f17512a)) {
                int i4 = oaVar.C;
                int i10 = this.C;
                if (i10 == i4 && this.D == oaVar.D && this.E == oaVar.E) {
                    if (i10 == 1) {
                        return this.f17513b == oaVar.f17513b;
                    }
                    if (i10 == 2) {
                        return this.f17514c == oaVar.f17514c;
                    }
                    if (i10 == 3) {
                        return this.f17515d == oaVar.f17515d;
                    }
                    if (i10 == 4) {
                        return b1.b(this.f17516e, oaVar.f17516e);
                    }
                    if (i10 == 5) {
                        return Arrays.equals(this.f17517f, oaVar.f17517f);
                    }
                    throw new AssertionError(s.f0.m(i10, "Invalid enum value: ", new StringBuilder(String.valueOf(i10).length() + 20)));
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        e(sb2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        String str = this.f17512a;
        boolean z2 = str == null;
        int iK = cf.g1.K(parcel, 20293);
        if (!z2) {
            cf.g1.D(parcel, 2, str);
        }
        long j = this.f17513b;
        if (j != 0) {
            cf.g1.J(parcel, 3, 8);
            parcel.writeLong(j);
        }
        if (this.f17514c) {
            cf.g1.J(parcel, 4, 4);
            parcel.writeInt(1);
        }
        double d10 = this.f17515d;
        if (d10 != 0.0d) {
            cf.g1.J(parcel, 5, 8);
            parcel.writeDouble(d10);
        }
        String str2 = this.f17516e;
        if (str2 != null) {
            cf.g1.D(parcel, 6, str2);
        }
        byte[] bArr = this.f17517f;
        if (bArr != null) {
            cf.g1.w(parcel, 7, bArr);
        }
        int i10 = this.C;
        if (i10 != 0) {
            cf.g1.J(parcel, 8, 4);
            parcel.writeInt(i10);
        }
        int i11 = this.D;
        if (i11 != 0) {
            cf.g1.J(parcel, 9, 4);
            parcel.writeInt(i11);
        }
        int i12 = this.E;
        if (i12 != 0) {
            cf.g1.J(parcel, 10, 4);
            parcel.writeInt(i12);
        }
        cf.g1.L(parcel, iK);
    }
}
