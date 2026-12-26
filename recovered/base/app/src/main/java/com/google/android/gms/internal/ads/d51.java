package com.google.android.gms.internal.ads;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d51 implements b51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d51 f7148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d51[] f7149b;

    static {
        d51 d51Var = new d51("ALWAYS_TRUE", 0);
        f7148a = d51Var;
        f7149b = new d51[]{d51Var, new d51("ALWAYS_FALSE", 1), new d51("IS_NULL", 2), new d51("NOT_NULL", 3)};
    }

    public static d51[] values() {
        return (d51[]) f7149b.clone();
    }

    @Override // java.lang.Enum
    public final /* synthetic */ String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "Predicates.alwaysTrue()";
        }
        if (iOrdinal == 1) {
            return "Predicates.alwaysFalse()";
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? super.toString() : "Predicates.notNull()";
        }
        return "Predicates.isNull()";
    }

    @Override // com.google.android.gms.internal.ads.b51
    public final /* synthetic */ boolean zza(Object obj) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return obj != null;
                }
                throw null;
            }
            if (obj == null) {
                return true;
            }
        }
        return false;
    }
}
