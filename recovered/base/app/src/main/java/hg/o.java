package hg;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f23462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o[] f23463b;

    /* JADX INFO: Fake field, exist only in values array */
    o EF0;

    static {
        o oVar = new o("SKIP", 0);
        o oVar2 = new o("TERMINATE", 1);
        f23462a = oVar2;
        o[] oVarArr = {oVar, oVar2};
        f23463b = oVarArr;
        j3.h(oVarArr);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f23463b.clone();
    }
}
