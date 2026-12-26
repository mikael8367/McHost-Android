package hg;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f23454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f23455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k[] f23456c;

    static {
        k kVar = new k("TOP_DOWN", 0);
        f23454a = kVar;
        k kVar2 = new k("BOTTOM_UP", 1);
        f23455b = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f23456c = kVarArr;
        j3.h(kVarArr);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f23456c.clone();
    }
}
