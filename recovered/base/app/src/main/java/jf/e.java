package jf;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f25022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f25023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ e[] f25024c;

    static {
        e eVar = new e("BOOM", 0);
        f25022a = eVar;
        e eVar2 = new e("BUILDER", 1);
        f25023b = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f25024c = eVarArr;
        j3.h(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f25024c.clone();
    }
}
