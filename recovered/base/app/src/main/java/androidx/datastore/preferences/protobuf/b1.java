package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.consent_sdk.m6;
import com.google.android.gms.internal.consent_sdk.n6;
import com.google.android.gms.internal.measurement.m2;
import com.google.android.gms.internal.measurement.n2;
import com.google.android.gms.internal.play_billing.e3;
import com.google.android.gms.internal.play_billing.f3;
import com.google.protobuf.z3;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1271e;

    public /* synthetic */ b1(AbstractMap abstractMap, int i4) {
        this.f1267a = i4;
        this.f1271e = abstractMap;
        this.f1268b = -1;
    }

    public Iterator a() {
        switch (this.f1267a) {
            case 0:
                if (((Iterator) this.f1270d) == null) {
                    this.f1270d = ((z0) this.f1271e).f1414b.entrySet().iterator();
                }
                break;
            default:
                if (((Iterator) this.f1270d) == null) {
                    this.f1270d = ((z3) this.f1271e).f18688c.entrySet().iterator();
                }
                break;
        }
        return (Iterator) this.f1270d;
    }

    public Iterator b() {
        switch (this.f1267a) {
            case 1:
                if (((Iterator) this.f1270d) == null) {
                    this.f1270d = ((m6) this.f1271e).f16029c.entrySet().iterator();
                }
                break;
            case 2:
                if (((Iterator) this.f1270d) == null) {
                    this.f1270d = ((m2) this.f1271e).f17447c.entrySet().iterator();
                }
                break;
            default:
                if (((Iterator) this.f1270d) == null) {
                    this.f1270d = ((e3) this.f1271e).f17983c.entrySet().iterator();
                }
                break;
        }
        return (Iterator) this.f1270d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1267a) {
            case 0:
                int i4 = this.f1268b + 1;
                z0 z0Var = (z0) this.f1271e;
                if (i4 >= z0Var.f1413a.size()) {
                    return !z0Var.f1414b.isEmpty() && a().hasNext();
                }
                return true;
            case 1:
                int i10 = this.f1268b + 1;
                m6 m6Var = (m6) this.f1271e;
                if (i10 >= m6Var.f16028b) {
                    return !m6Var.f16029c.isEmpty() && b().hasNext();
                }
                return true;
            case 2:
                int i11 = this.f1268b + 1;
                m2 m2Var = (m2) this.f1271e;
                if (i11 >= m2Var.f17446b) {
                    return !m2Var.f17447c.isEmpty() && b().hasNext();
                }
                return true;
            case 3:
                int i12 = this.f1268b + 1;
                e3 e3Var = (e3) this.f1271e;
                if (i12 >= e3Var.f17982b) {
                    return !e3Var.f17983c.isEmpty() && b().hasNext();
                }
                return true;
            case 4:
                int i13 = this.f1268b + 1;
                z3 z3Var = (z3) this.f1271e;
                if (i13 >= z3Var.f18687b.size()) {
                    return !z3Var.f18688c.isEmpty() && a().hasNext();
                }
                return true;
            default:
                return this.f1268b < ((Object[]) this.f1270d).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1267a) {
            case 0:
                this.f1269c = true;
                int i4 = this.f1268b + 1;
                this.f1268b = i4;
                z0 z0Var = (z0) this.f1271e;
                return i4 < z0Var.f1413a.size() ? (Map.Entry) z0Var.f1413a.get(this.f1268b) : (Map.Entry) a().next();
            case 1:
                this.f1269c = true;
                int i10 = this.f1268b + 1;
                this.f1268b = i10;
                m6 m6Var = (m6) this.f1271e;
                return i10 < m6Var.f16028b ? (n6) m6Var.f16027a[i10] : (Map.Entry) b().next();
            case 2:
                this.f1269c = true;
                int i11 = this.f1268b + 1;
                this.f1268b = i11;
                m2 m2Var = (m2) this.f1271e;
                return i11 < m2Var.f17446b ? (n2) m2Var.f17445a[i11] : (Map.Entry) b().next();
            case 3:
                this.f1269c = true;
                int i12 = this.f1268b + 1;
                this.f1268b = i12;
                e3 e3Var = (e3) this.f1271e;
                return i12 < e3Var.f17982b ? (f3) e3Var.f17981a[i12] : (Map.Entry) b().next();
            case 4:
                this.f1269c = true;
                int i13 = this.f1268b + 1;
                this.f1268b = i13;
                z3 z3Var = (z3) this.f1271e;
                return i13 < z3Var.f18687b.size() ? (Map.Entry) z3Var.f18687b.get(this.f1268b) : (Map.Entry) a().next();
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f1269c = false;
                Object[] objArr = (Object[]) this.f1270d;
                int i14 = this.f1268b;
                this.f1268b = i14 + 1;
                return objArr[i14];
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i4 = this.f1267a;
        Object obj = this.f1271e;
        switch (i4) {
            case 0:
                z0 z0Var = (z0) obj;
                if (!this.f1269c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1269c = false;
                int i10 = z0.f1412f;
                z0Var.c();
                if (this.f1268b >= z0Var.f1413a.size()) {
                    a().remove();
                    return;
                }
                int i11 = this.f1268b;
                this.f1268b = i11 - 1;
                z0Var.i(i11);
                return;
            case 1:
                if (!this.f1269c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1269c = false;
                m6 m6Var = (m6) obj;
                int i12 = m6.C;
                m6Var.h();
                int i13 = this.f1268b;
                if (i13 >= m6Var.f16028b) {
                    b().remove();
                    return;
                } else {
                    this.f1268b = i13 - 1;
                    m6Var.f(i13);
                    return;
                }
            case 2:
                if (!this.f1269c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1269c = false;
                m2 m2Var = (m2) obj;
                m2Var.g();
                int i14 = this.f1268b;
                if (i14 >= m2Var.f17446b) {
                    b().remove();
                    return;
                } else {
                    this.f1268b = i14 - 1;
                    m2Var.e(i14);
                    return;
                }
            case 3:
                if (!this.f1269c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1269c = false;
                e3 e3Var = (e3) obj;
                int i15 = e3.C;
                e3Var.h();
                int i16 = this.f1268b;
                if (i16 >= e3Var.f17982b) {
                    b().remove();
                    return;
                } else {
                    this.f1268b = i16 - 1;
                    e3Var.f(i16);
                    return;
                }
            case 4:
                z3 z3Var = (z3) obj;
                if (!this.f1269c) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.f1269c = false;
                int i17 = z3.D;
                z3Var.c();
                if (this.f1268b >= z3Var.f18687b.size()) {
                    a().remove();
                    return;
                }
                int i18 = this.f1268b;
                this.f1268b = i18 - 1;
                z3Var.h(i18);
                return;
            default:
                if (this.f1269c) {
                    throw new IllegalStateException();
                }
                ((sh.d) obj).remove(((Object[]) this.f1270d)[this.f1268b - 1]);
                this.f1269c = true;
                return;
        }
    }

    public /* synthetic */ b1(m6 m6Var) {
        this.f1267a = 1;
        Objects.requireNonNull(m6Var);
        this.f1271e = m6Var;
        this.f1268b = -1;
    }

    public /* synthetic */ b1(m2 m2Var) {
        this.f1267a = 2;
        Objects.requireNonNull(m2Var);
        this.f1271e = m2Var;
        this.f1268b = -1;
    }

    public /* synthetic */ b1(e3 e3Var) {
        this.f1267a = 3;
        Objects.requireNonNull(e3Var);
        this.f1271e = e3Var;
        this.f1268b = -1;
    }

    public b1(sh.d dVar, Object[] objArr) {
        this.f1267a = 5;
        this.f1271e = dVar;
        this.f1268b = 0;
        this.f1269c = true;
        this.f1270d = objArr;
    }
}
