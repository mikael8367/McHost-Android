package j5;

import cf.sj;
import java.io.IOException;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f24830d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f24831e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h5.a db2, String sql, c cVar) {
        super(db2, sql);
        m.f(db2, "db");
        m.f(sql, "sql");
        this.f24831e = cVar;
    }

    @Override // g5.c
    public boolean C() {
        switch (this.f24830d) {
            case 0:
                return ((e) this.f24831e).C();
            default:
                return super.C();
        }
    }

    @Override // g5.c
    public final String S(int i4) {
        switch (this.f24830d) {
            case 0:
                return ((e) this.f24831e).S(i4);
            case 1:
                k();
                sj.u(21, "no row");
                throw null;
            default:
                k();
                sj.u(21, "no row");
                throw null;
        }
    }

    @Override // g5.c
    public final void b(int i4, double d10) {
        switch (this.f24830d) {
            case 0:
                ((e) this.f24831e).b(i4, d10);
                return;
            case 1:
                k();
                ((h5.f) this.f24831e).b(i4, d10);
                return;
            default:
                k();
                sj.u(25, "column index out of range");
                throw null;
        }
    }

    @Override // g5.c
    public final boolean c0() {
        switch (this.f24830d) {
            case 0:
                e eVar = (e) this.f24831e;
                boolean zC0 = eVar.c0();
                boolean zEqualsIgnoreCase = eVar.S(0).equalsIgnoreCase("wal");
                h5.a aVar = this.f24835a;
                if (zEqualsIgnoreCase) {
                    aVar.B();
                } else {
                    aVar.m();
                }
                return zC0;
            case 1:
                k();
                ((h5.f) this.f24831e).a();
                return false;
            default:
                int iOrdinal = ((c) this.f24831e).ordinal();
                h5.a aVar2 = this.f24835a;
                if (iOrdinal == 0) {
                    aVar2.E();
                    aVar2.P();
                    return false;
                }
                if (iOrdinal == 1) {
                    aVar2.P();
                    return false;
                }
                if (iOrdinal == 2) {
                    aVar2.j();
                    return false;
                }
                if (iOrdinal == 3) {
                    aVar2.G();
                    return false;
                }
                if (iOrdinal != 4) {
                    throw new bb.m(false);
                }
                aVar2.u();
                return false;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f24830d) {
            case 0:
                ((e) this.f24831e).close();
                break;
            case 1:
                ((h5.f) this.f24831e).close();
                this.f24837c = true;
                break;
            default:
                this.f24837c = true;
                break;
        }
    }

    @Override // g5.c
    public final void e(int i4, long j) {
        switch (this.f24830d) {
            case 0:
                ((e) this.f24831e).e(i4, j);
                return;
            case 1:
                k();
                ((h5.f) this.f24831e).e(i4, j);
                return;
            default:
                k();
                sj.u(25, "column index out of range");
                throw null;
        }
    }

    @Override // g5.c
    public final void f(int i4) {
        switch (this.f24830d) {
            case 0:
                ((e) this.f24831e).f(i4);
                return;
            case 1:
                k();
                ((h5.f) this.f24831e).f(i4);
                return;
            default:
                k();
                sj.u(25, "column index out of range");
                throw null;
        }
    }

    @Override // g5.c
    public final int getColumnCount() {
        switch (this.f24830d) {
            case 0:
                return ((e) this.f24831e).getColumnCount();
            case 1:
                k();
                return 0;
            default:
                k();
                return 0;
        }
    }

    @Override // g5.c
    public final String getColumnName(int i4) {
        switch (this.f24830d) {
            case 0:
                return ((e) this.f24831e).getColumnName(i4);
            case 1:
                k();
                sj.u(21, "no row");
                throw null;
            default:
                k();
                sj.u(21, "no row");
                throw null;
        }
    }

    @Override // g5.c
    public final double getDouble(int i4) {
        switch (this.f24830d) {
            case 0:
                return ((e) this.f24831e).getDouble(i4);
            case 1:
                k();
                sj.u(21, "no row");
                throw null;
            default:
                k();
                sj.u(21, "no row");
                throw null;
        }
    }

    @Override // g5.c
    public final long getLong(int i4) {
        switch (this.f24830d) {
            case 0:
                return ((e) this.f24831e).getLong(i4);
            case 1:
                k();
                sj.u(21, "no row");
                throw null;
            default:
                k();
                sj.u(21, "no row");
                throw null;
        }
    }

    @Override // j5.f, g5.c
    public void h() {
        switch (this.f24830d) {
            case 0:
                ((e) this.f24831e).h();
                break;
            case 1:
                k();
                ((h5.f) this.f24831e).h();
                break;
            default:
                super.h();
                break;
        }
    }

    @Override // g5.c
    public final boolean isNull(int i4) {
        switch (this.f24830d) {
            case 0:
                return ((e) this.f24831e).isNull(i4);
            case 1:
                k();
                sj.u(21, "no row");
                throw null;
            default:
                k();
                sj.u(21, "no row");
                throw null;
        }
    }

    @Override // j5.f, g5.c
    public void reset() {
        switch (this.f24830d) {
            case 0:
                ((e) this.f24831e).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // g5.c
    public final void x(int i4, String value) {
        switch (this.f24830d) {
            case 0:
                m.f(value, "value");
                ((e) this.f24831e).x(i4, value);
                return;
            case 1:
                m.f(value, "value");
                k();
                ((h5.f) this.f24831e).o(i4, value);
                return;
            default:
                m.f(value, "value");
                k();
                sj.u(25, "column index out of range");
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h5.a db2, String sql, e eVar) {
        super(db2, sql);
        m.f(db2, "db");
        m.f(sql, "sql");
        this.f24831e = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h5.a db2, String sql) {
        super(db2, sql);
        m.f(db2, "db");
        m.f(sql, "sql");
        this.f24831e = db2.r(sql);
    }
}
