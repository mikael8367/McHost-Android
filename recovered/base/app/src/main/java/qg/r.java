package qg;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ r[] f31182a;

    /* JADX INFO: Fake field, exist only in values array */
    r EF5;

    static {
        r[] rVarArr = {new r("PUBLIC", 0), new r("PROTECTED", 1), new r("INTERNAL", 2), new r("PRIVATE", 3)};
        f31182a = rVarArr;
        j3.h(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f31182a.clone();
    }
}
