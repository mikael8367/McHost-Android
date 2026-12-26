package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n3 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f5 f24408b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n3(f5 f5Var, int i4) {
        super(1);
        this.f24407a = i4;
        this.f24408b = f5Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f24407a) {
            case 0:
                return new m2.i(cf.c1.a(0, (int) this.f24408b.f24123b.f()));
            default:
                ((Number) obj).floatValue();
                m2.b bVar = this.f24408b.f24124c;
                if (bVar != null) {
                    return Float.valueOf(bVar.W(56));
                }
                throw new IllegalArgumentException("SheetState did not have a density attached. Are you using SheetState with BottomSheetScaffold or ModalBottomSheet component?");
        }
    }
}
