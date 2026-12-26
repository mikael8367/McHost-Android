package q6;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f30359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f30360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f30361c;

    static {
        f fVar = new f("FILL", 0);
        f30359a = fVar;
        f fVar2 = new f("FIT", 1);
        f30360b = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f30361c = fVarArr;
        j3.h(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f30361c.clone();
    }
}
