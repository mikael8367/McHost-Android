package t6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p6.c f32837a = new p6.c();

    public static final boolean a(p6.i iVar) {
        int iOrdinal = iVar.f29681e.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        if (iOrdinal == 2) {
            return iVar.f29700y.f29652a == null && (iVar.f29697v instanceof q6.c);
        }
        throw new bb.m(false);
    }
}
