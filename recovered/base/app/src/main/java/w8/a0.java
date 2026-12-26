package w8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v8.b f34738a;

    public a0(v8.b bVar) {
        z.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", (bVar.f34195b == 0 || bVar.f34196c == null) ? false : true);
        this.f34738a = bVar;
    }
}
