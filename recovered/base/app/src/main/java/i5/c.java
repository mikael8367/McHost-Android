package i5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import cf.j5;
import com.unity3d.services.core.di.k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f23632b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f23633c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f23634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f23635e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f23636a;

    static {
        vf.e eVar = vf.e.f34442a;
        f23634d = j5.y(eVar, new k(24));
        f23635e = j5.y(eVar, new k(25));
    }

    public c(SQLiteDatabase sQLiteDatabase) {
        this.f23636a = sQLiteDatabase;
    }

    @Override // h5.a
    public final boolean B() {
        return this.f23636a.enableWriteAheadLogging();
    }

    @Override // h5.a
    public final void D(Object[] objArr) {
        this.f23636a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    @Override // h5.a
    public final void E() {
        this.f23636a.setTransactionSuccessful();
    }

    @Override // h5.a
    public final void G() {
        this.f23636a.beginTransactionNonExclusive();
    }

    @Override // h5.a
    public final Cursor K(h5.e eVar) {
        Cursor cursorRawQueryWithFactory = this.f23636a.rawQueryWithFactory(new a(new b(eVar), 1), eVar.I(), f23633c, null);
        m.e(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // h5.a
    public final Cursor N(String str) {
        return K(new com.google.android.gms.internal.p000firebaseauthapi.f(str));
    }

    @Override // h5.a
    public final void P() {
        this.f23636a.endTransaction();
    }

    @Override // h5.a
    public final Cursor U(h5.e eVar, CancellationSignal cancellationSignal) {
        Cursor cursorRawQueryWithFactory = this.f23636a.rawQueryWithFactory(new a(eVar, 0), eVar.I(), f23633c, null, cancellationSignal);
        m.e(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // h5.a
    public final boolean a0() {
        return this.f23636a.isWriteAheadLoggingEnabled();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23636a.close();
    }

    @Override // h5.a
    public final int e0(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(f23632b[3]);
        sb2.append("WorkSpec SET ");
        int i4 = 0;
        for (String str : contentValues.keySet()) {
            sb2.append(i4 > 0 ? "," : "");
            sb2.append(str);
            objArr2[i4] = contentValues.get(str);
            sb2.append("=?");
            i4++;
        }
        for (int i10 = size; i10 < length; i10++) {
            objArr2[i10] = objArr[i10 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb2.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        h5.f fVarR = r(sb2.toString());
        we.c.f(fVarR, objArr2);
        return ((j) fVarR).f23660b.executeUpdateDelete();
    }

    @Override // h5.a
    public final boolean g() {
        return this.f23636a.inTransaction();
    }

    @Override // h5.a
    public final boolean isOpen() {
        return this.f23636a.isOpen();
    }

    @Override // h5.a
    public final void j() {
        this.f23636a.beginTransaction();
    }

    @Override // h5.a
    public final void m() {
        this.f23636a.disableWriteAheadLogging();
    }

    @Override // h5.a
    public final void n(String sql) {
        m.f(sql, "sql");
        this.f23636a.execSQL(sql);
    }

    @Override // h5.a
    public final h5.f r(String sql) {
        m.f(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f23636a.compileStatement(sql);
        m.e(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new j(sQLiteStatementCompileStatement);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, vf.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, vf.d] */
    @Override // h5.a
    public final void u() throws IllegalAccessException, InvocationTargetException {
        ?? r7 = f23635e;
        if (((Method) r7.getValue()) != null) {
            ?? r10 = f23634d;
            if (((Method) r10.getValue()) != null) {
                Method method = (Method) r7.getValue();
                m.c(method);
                Method method2 = (Method) r10.getValue();
                m.c(method2);
                Object objInvoke = method2.invoke(this.f23636a, null);
                if (objInvoke == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                method.invoke(objInvoke, 0, null, 0, null);
                return;
            }
        }
        j();
    }
}
