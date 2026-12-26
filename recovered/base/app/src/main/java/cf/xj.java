package cf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xj f5308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xj f5309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ xj[] f5310c;

    static {
        xj xjVar = new xj("JAR", 0);
        f5308a = xjVar;
        xj xjVar2 = new xj("ARCHIVE", 1);
        f5309b = xjVar2;
        xj[] xjVarArr = {xjVar, xjVar2};
        f5310c = xjVarArr;
        j3.h(xjVarArr);
    }

    public static xj valueOf(String str) {
        return (xj) Enum.valueOf(xj.class, str);
    }

    public static xj[] values() {
        return (xj[]) f5310c.clone();
    }
}
