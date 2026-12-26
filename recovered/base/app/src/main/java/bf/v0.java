package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2761c;

    public /* synthetic */ v0(long j, String str, boolean z2) {
        this.f2759a = z2;
        this.f2760b = j;
        this.f2761c = str;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        boolean z2 = this.f2759a;
        long j = this.f2760b;
        g5.c cVarJ0 = ((g5.a) obj).j0("UPDATE remote_bindings SET enabled=?,generation=MAX(generation,?) WHERE localId=? AND deleted=0");
        try {
            cVarJ0.e(1, z2 ? 1L : 0L);
            cVarJ0.e(2, j);
            String str = this.f2761c;
            if (str == null) {
                cVarJ0.f(3);
            } else {
                cVarJ0.x(3, str);
            }
            cVarJ0.c0();
            return vf.r.f34459a;
        } finally {
            cVarJ0.close();
        }
    }
}
