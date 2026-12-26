package cj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5520d;

    public c(int i4, String str, bj.a aVar, bj.a aVar2) {
        super(aVar, aVar2);
        if (i4 == 0) {
            throw new NullPointerException("Event Type must be provided.");
        }
        this.f5519c = i4;
        if (str == null) {
            throw new NullPointerException("Value must be provided.");
        }
        this.f5520d = str;
    }

    @Override // cj.e
    public final String a() {
        return "type=" + x8.b.h(this.f5519c) + ", value=" + this.f5520d;
    }

    @Override // cj.e
    public final int b() {
        return 2;
    }
}
