package ki;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f26084b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26085a;

    public b() {
        this.f26085a = 0;
    }

    @Override // ki.c
    public final int b(c cVar) {
        int i4 = this.f26085a;
        if (cVar != null) {
            int type = cVar.getType();
            if (type == 0) {
                return -1;
            }
            if (type != 1 && type != 2) {
                if (type != 3) {
                    if (type == 4) {
                        return -1;
                    }
                    throw new IllegalStateException("invalid item: " + cVar.getClass());
                }
                int i10 = ((b) cVar).f26085a;
                if (i4 < i10) {
                    return -1;
                }
                if (i4 == i10) {
                    return 0;
                }
            }
        } else if (i4 == 0) {
            return 0;
        }
        return 1;
    }

    @Override // ki.c
    public final boolean d() {
        return this.f26085a == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && b.class == obj.getClass() && this.f26085a == ((b) obj).f26085a;
    }

    @Override // ki.c
    public final int getType() {
        return 3;
    }

    public final int hashCode() {
        return this.f26085a;
    }

    public final String toString() {
        return Integer.toString(this.f26085a);
    }

    public b(String str) {
        this.f26085a = Integer.parseInt(str);
    }
}
