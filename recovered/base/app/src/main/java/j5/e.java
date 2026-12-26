package j5;

import android.database.Cursor;
import cf.sj;
import java.util.Arrays;
import kotlin.jvm.internal.m;
import q5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f {
    public String[] C;
    public byte[][] D;
    public Cursor E;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f24832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f24833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double[] f24834f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h5.a db2, String sql) {
        super(db2, sql);
        m.f(db2, "db");
        m.f(sql, "sql");
        this.f24832d = new int[0];
        this.f24833e = new long[0];
        this.f24834f = new double[0];
        this.C = new String[0];
        this.D = new byte[0][];
    }

    public static void X(Cursor cursor, int i4) {
        if (i4 < 0 || i4 >= cursor.getColumnCount()) {
            sj.u(25, "column index out of range");
            throw null;
        }
    }

    public final void I(int i4, int i10) {
        int i11 = i10 + 1;
        int[] iArr = this.f24832d;
        if (iArr.length < i11) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            m.e(iArrCopyOf, "copyOf(...)");
            this.f24832d = iArrCopyOf;
        }
        if (i4 == 1) {
            long[] jArr = this.f24833e;
            if (jArr.length < i11) {
                long[] jArrCopyOf = Arrays.copyOf(jArr, i11);
                m.e(jArrCopyOf, "copyOf(...)");
                this.f24833e = jArrCopyOf;
                return;
            }
            return;
        }
        if (i4 == 2) {
            double[] dArr = this.f24834f;
            if (dArr.length < i11) {
                double[] dArrCopyOf = Arrays.copyOf(dArr, i11);
                m.e(dArrCopyOf, "copyOf(...)");
                this.f24834f = dArrCopyOf;
                return;
            }
            return;
        }
        if (i4 == 3) {
            String[] strArr = this.C;
            if (strArr.length < i11) {
                Object[] objArrCopyOf = Arrays.copyOf(strArr, i11);
                m.e(objArrCopyOf, "copyOf(...)");
                this.C = (String[]) objArrCopyOf;
                return;
            }
            return;
        }
        if (i4 != 4) {
            return;
        }
        byte[][] bArr = this.D;
        if (bArr.length < i11) {
            Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i11);
            m.e(objArrCopyOf2, "copyOf(...)");
            this.D = (byte[][]) objArrCopyOf2;
        }
    }

    public final void Q() {
        if (this.E == null) {
            this.E = this.f24835a.K(new j(this, 23));
        }
    }

    @Override // g5.c
    public final String S(int i4) {
        k();
        Cursor cursorL0 = l0();
        X(cursorL0, i4);
        String string = cursorL0.getString(i4);
        m.e(string, "getString(...)");
        return string;
    }

    @Override // g5.c
    public final void b(int i4, double d10) {
        k();
        I(2, i4);
        this.f24832d[i4] = 2;
        this.f24834f[i4] = d10;
    }

    @Override // g5.c
    public final boolean c0() {
        k();
        Q();
        Cursor cursor = this.E;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.f24837c) {
            h();
            reset();
        }
        this.f24837c = true;
    }

    @Override // g5.c
    public final void e(int i4, long j) {
        k();
        I(1, i4);
        this.f24832d[i4] = 1;
        this.f24833e[i4] = j;
    }

    @Override // g5.c
    public final void f(int i4) {
        k();
        I(5, i4);
        this.f24832d[i4] = 5;
    }

    @Override // g5.c
    public final int getColumnCount() {
        k();
        Q();
        Cursor cursor = this.E;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // g5.c
    public final String getColumnName(int i4) {
        k();
        Q();
        Cursor cursor = this.E;
        if (cursor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        X(cursor, i4);
        String columnName = cursor.getColumnName(i4);
        m.e(columnName, "getColumnName(...)");
        return columnName;
    }

    @Override // g5.c
    public final double getDouble(int i4) {
        k();
        Cursor cursorL0 = l0();
        X(cursorL0, i4);
        return cursorL0.getDouble(i4);
    }

    @Override // g5.c
    public final long getLong(int i4) {
        k();
        Cursor cursorL0 = l0();
        X(cursorL0, i4);
        return cursorL0.getLong(i4);
    }

    @Override // j5.f, g5.c
    public final void h() {
        k();
        this.f24832d = new int[0];
        this.f24833e = new long[0];
        this.f24834f = new double[0];
        this.C = new String[0];
        this.D = new byte[0][];
    }

    @Override // g5.c
    public final boolean isNull(int i4) {
        k();
        Cursor cursorL0 = l0();
        X(cursorL0, i4);
        return cursorL0.isNull(i4);
    }

    public final Cursor l0() {
        Cursor cursor = this.E;
        if (cursor != null) {
            return cursor;
        }
        sj.u(21, "no row");
        throw null;
    }

    @Override // j5.f, g5.c
    public final void reset() {
        k();
        Cursor cursor = this.E;
        if (cursor != null) {
            cursor.close();
        }
        this.E = null;
    }

    @Override // g5.c
    public final void x(int i4, String value) {
        m.f(value, "value");
        k();
        I(3, i4);
        this.f24832d[i4] = 3;
        this.C[i4] = value;
    }
}
