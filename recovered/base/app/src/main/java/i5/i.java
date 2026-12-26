package i5;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class i implements h5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f23659a;

    public i(SQLiteProgram delegate) {
        m.f(delegate, "delegate");
        this.f23659a = delegate;
    }

    @Override // h5.d
    public final void H(int i4, byte[] bArr) {
        this.f23659a.bindBlob(i4, bArr);
    }

    @Override // h5.d
    public final void b(int i4, double d10) {
        this.f23659a.bindDouble(i4, d10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23659a.close();
    }

    @Override // h5.d
    public final void e(int i4, long j) {
        this.f23659a.bindLong(i4, j);
    }

    @Override // h5.d
    public final void f(int i4) {
        this.f23659a.bindNull(i4);
    }

    @Override // h5.d
    public final void h() {
        this.f23659a.clearBindings();
    }

    @Override // h5.d
    public final void o(int i4, String value) {
        m.f(value, "value");
        this.f23659a.bindString(i4, value);
    }
}
