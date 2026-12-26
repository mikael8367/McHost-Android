package s5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f32019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f32020b;

    static {
        String strG = r5.v.g("WrkDbPathHelper");
        kotlin.jvm.internal.m.e(strG, "tagWithPrefix(\"WrkDbPathHelper\")");
        f32019a = strG;
        f32020b = new String[]{"-journal", "-shm", "-wal"};
    }
}
