package i5;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f23641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f23642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f23643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f23644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f23645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f23646f;

    static {
        f fVar = new f("ON_CONFIGURE", 0);
        f23641a = fVar;
        f fVar2 = new f("ON_CREATE", 1);
        f23642b = fVar2;
        f fVar3 = new f("ON_UPGRADE", 2);
        f23643c = fVar3;
        f fVar4 = new f("ON_DOWNGRADE", 3);
        f23644d = fVar4;
        f fVar5 = new f("ON_OPEN", 4);
        f23645e = fVar5;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5};
        f23646f = fVarArr;
        j3.h(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f23646f.clone();
    }
}
