package ki;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f26083a;

    public a(String str) {
        this.f26083a = new BigInteger(str);
    }

    @Override // ki.c
    public final int b(c cVar) {
        BigInteger bigInteger = this.f26083a;
        if (cVar == null) {
            return !BigInteger.ZERO.equals(bigInteger) ? 1 : 0;
        }
        int type = cVar.getType();
        if (type == 0) {
            return bigInteger.compareTo(((a) cVar).f26083a);
        }
        if (type == 1 || type == 2 || type == 3 || type == 4) {
            return 1;
        }
        throw new IllegalStateException("invalid item: " + cVar.getClass());
    }

    @Override // ki.c
    public final boolean d() {
        return BigInteger.ZERO.equals(this.f26083a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return this.f26083a.equals(((a) obj).f26083a);
    }

    @Override // ki.c
    public final int getType() {
        return 0;
    }

    public final int hashCode() {
        return this.f26083a.hashCode();
    }

    public final String toString() {
        return this.f26083a.toString();
    }
}
