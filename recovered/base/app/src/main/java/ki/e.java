package ki;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26086a;

    public e(String str) {
        this.f26086a = Long.parseLong(str);
    }

    @Override // ki.c
    public final int b(c cVar) {
        long j = this.f26086a;
        if (cVar != null) {
            int type = cVar.getType();
            if (type == 0) {
                return -1;
            }
            if (type != 1 && type != 2 && type != 3) {
                if (type != 4) {
                    throw new IllegalStateException("invalid item: " + cVar.getClass());
                }
                long j10 = ((e) cVar).f26086a;
                if (j < j10) {
                    return -1;
                }
                if (j == j10) {
                    return 0;
                }
            }
        } else if (j == 0) {
            return 0;
        }
        return 1;
    }

    @Override // ki.c
    public final boolean d() {
        return this.f26086a == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e.class == obj.getClass() && this.f26086a == ((e) obj).f26086a;
    }

    @Override // ki.c
    public final int getType() {
        return 4;
    }

    public final int hashCode() {
        long j = this.f26086a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return Long.toString(this.f26086a);
    }
}
