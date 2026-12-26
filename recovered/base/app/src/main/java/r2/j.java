package r2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends g {
    public final /* synthetic */ k D;

    public j(k kVar) {
        this.D = kVar;
    }

    @Override // r2.g
    public final String i() {
        h hVar = (h) this.D.f31263a.get();
        if (hVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + hVar.f31259a + "]";
    }
}
