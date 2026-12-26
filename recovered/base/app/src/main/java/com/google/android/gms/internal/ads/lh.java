package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum lh implements hp1 {
    UNSUPPORTED(0),
    ARM7(2),
    X86(4),
    ARM64(5),
    X86_64(6),
    RISCV64(7),
    UNKNOWN(999);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10224a;

    lh(int i4) {
        this.f10224a = i4;
    }

    public static lh a(int i4) {
        if (i4 == 0) {
            return UNSUPPORTED;
        }
        if (i4 == 2) {
            return ARM7;
        }
        if (i4 == 999) {
            return UNKNOWN;
        }
        if (i4 == 4) {
            return X86;
        }
        if (i4 == 5) {
            return ARM64;
        }
        if (i4 == 6) {
            return X86_64;
        }
        if (i4 != 7) {
            return null;
        }
        return RISCV64;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10224a);
    }

    @Override // com.google.android.gms.internal.ads.hp1
    public final int zza() {
        return this.f10224a;
    }
}
