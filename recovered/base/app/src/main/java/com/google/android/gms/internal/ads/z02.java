package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z02 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z02 f15507d = new z02(new ii[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r71 f15509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15510c;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
    }

    public z02(ii... iiVarArr) {
        this.f15509b = v61.o(iiVarArr);
        this.f15508a = iiVarArr.length;
        int i4 = 0;
        while (i4 < this.f15509b.f12348d) {
            int i10 = i4 + 1;
            int i11 = i10;
            while (true) {
                r71 r71Var = this.f15509b;
                if (i11 < r71Var.f12348d) {
                    if (((ii) r71Var.get(i4)).equals(this.f15509b.get(i11))) {
                        yv0.I("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                    }
                    i11++;
                }
            }
            i4 = i10;
        }
    }

    public final ii a(int i4) {
        return (ii) this.f15509b.get(i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z02.class != obj.getClass()) {
            return false;
        }
        z02 z02Var = (z02) obj;
        return this.f15508a == z02Var.f15508a && this.f15509b.equals(z02Var.f15509b);
    }

    public final int hashCode() {
        int i4 = this.f15510c;
        if (i4 != 0) {
            return i4;
        }
        int iHashCode = this.f15509b.hashCode();
        this.f15510c = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.f15509b.toString();
    }
}
