package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f1371c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f1372a = z0.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1373b;

    static {
        new r(0);
    }

    public r() {
    }

    public static void b(m mVar, s1 s1Var, int i4, Object obj) {
        if (s1Var == s1.f1382d) {
            mVar.T(i4, 3);
            ((a) obj).b(mVar);
            mVar.T(i4, 4);
        }
        mVar.T(i4, s1Var.f1386b);
        switch (s1Var.ordinal()) {
            case 0:
                mVar.N(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                mVar.L(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                mVar.X(((Long) obj).longValue());
                break;
            case 3:
                mVar.X(((Long) obj).longValue());
                break;
            case 4:
                mVar.P(((Integer) obj).intValue());
                break;
            case 5:
                mVar.N(((Long) obj).longValue());
                break;
            case 6:
                mVar.L(((Integer) obj).intValue());
                break;
            case 7:
                mVar.F(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof g)) {
                    mVar.S((String) obj);
                } else {
                    mVar.J((g) obj);
                }
                break;
            case 9:
                ((a) obj).b(mVar);
                break;
            case 10:
                a aVar = (a) obj;
                mVar.getClass();
                mVar.V(((w) aVar).a(null));
                aVar.b(mVar);
                break;
            case 11:
                if (!(obj instanceof g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    mVar.V(length);
                    mVar.G(bArr, 0, length);
                } else {
                    mVar.J((g) obj);
                }
                break;
            case 12:
                mVar.V(((Integer) obj).intValue());
                break;
            case 13:
                mVar.P(((Integer) obj).intValue());
                break;
            case 14:
                mVar.L(((Integer) obj).intValue());
                break;
            case 15:
                mVar.N(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                mVar.V((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                mVar.X((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.f1373b) {
            return;
        }
        z0 z0Var = this.f1372a;
        int size = z0Var.f1413a.size();
        for (int i4 = 0; i4 < size; i4++) {
            Map.Entry entryD = z0Var.d(i4);
            if (entryD.getValue() instanceof w) {
                w wVar = (w) entryD.getValue();
                wVar.getClass();
                u0 u0Var = u0.f1397c;
                u0Var.getClass();
                u0Var.a(wVar.getClass()).b(wVar);
                wVar.h();
            }
        }
        if (!z0Var.f1415c) {
            if (z0Var.f1413a.size() > 0) {
                z0Var.d(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = z0Var.e().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!z0Var.f1415c) {
            z0Var.f1414b = z0Var.f1414b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(z0Var.f1414b);
            z0Var.f1417e = z0Var.f1417e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(z0Var.f1417e);
            z0Var.f1415c = true;
        }
        this.f1373b = true;
    }

    public final Object clone() {
        r rVar = new r();
        z0 z0Var = this.f1372a;
        if (z0Var.f1413a.size() > 0) {
            Map.Entry entryD = z0Var.d(0);
            if (entryD.getKey() != null) {
                throw new ClassCastException();
            }
            entryD.getValue();
            throw null;
        }
        Iterator it = z0Var.e().iterator();
        if (!it.hasNext()) {
            return rVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return this.f1372a.equals(((r) obj).f1372a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1372a.hashCode();
    }

    public r(int i4) {
        a();
        a();
    }
}
