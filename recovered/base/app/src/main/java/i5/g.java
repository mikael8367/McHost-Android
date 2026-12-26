package i5;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import cf.g1;
import com.google.android.gms.internal.ads.sy0;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends SQLiteOpenHelper {
    public static final /* synthetic */ int D = 0;
    public boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q5.j f23648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sy0 f23649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f23650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k5.a f23652f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, String str, final q5.j jVar, final sy0 callback, boolean z2) {
        String string;
        super(context, str, null, callback.f12996b, new DatabaseErrorHandler() { // from class: i5.d
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i4 = g.D;
                m.c(sQLiteDatabase);
                c cVarK = g1.k(jVar, sQLiteDatabase);
                callback.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + cVarK + ".path");
                SQLiteDatabase sQLiteDatabase2 = cVarK.f23636a;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        sy0.a(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object second = ((Pair) it.next()).second;
                                m.e(second, "second");
                                sy0.a((String) second);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                sy0.a(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    cVarK.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        m.f(context, "context");
        m.f(callback, "callback");
        this.f23647a = context;
        this.f23648b = jVar;
        this.f23649c = callback;
        this.f23650d = z2;
        if (str == null) {
            string = UUID.randomUUID().toString();
            m.e(string, "toString(...)");
        } else {
            string = str;
        }
        this.f23652f = new k5.a(string, context.getCacheDir(), false);
    }

    public final SQLiteDatabase I(boolean z2) throws Throwable {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z8 = this.C;
        Context context = this.f23647a;
        if (databaseName != null && !z8 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z2) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                m.c(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            m.c(readableDatabase3);
            return readableDatabase3;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z2) {
                    readableDatabase2 = getWritableDatabase();
                    m.c(readableDatabase2);
                } else {
                    readableDatabase2 = getReadableDatabase();
                    m.c(readableDatabase2);
                }
                return readableDatabase2;
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof e) {
                    e eVar = (e) th;
                    int iOrdinal = eVar.f23639a.ordinal();
                    th = eVar.f23640b;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        throw new bb.m(false);
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                if (!(th instanceof SQLiteException) || databaseName == null || !this.f23650d) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z2) {
                        readableDatabase = getWritableDatabase();
                        m.c(readableDatabase);
                    } else {
                        readableDatabase = getReadableDatabase();
                        m.c(readableDatabase);
                    }
                    return readableDatabase;
                } catch (e e10) {
                    throw e10.f23640b;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        k5.a aVar = this.f23652f;
        try {
            aVar.a(aVar.f25427a);
            super.close();
            this.f23648b.f30337b = null;
            this.C = false;
        } finally {
            aVar.b();
        }
    }

    public final h5.a k(boolean z2) {
        k5.a aVar = this.f23652f;
        try {
            aVar.a((this.C || getDatabaseName() == null) ? false : true);
            this.f23651e = false;
            SQLiteDatabase sQLiteDatabaseI = I(z2);
            if (!this.f23651e) {
                return g1.k(this.f23648b, sQLiteDatabaseI);
            }
            close();
            return k(z2);
        } finally {
            aVar.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase db2) {
        m.f(db2, "db");
        boolean z2 = this.f23651e;
        sy0 sy0Var = this.f23649c;
        if (!z2 && sy0Var.f12996b != db2.getVersion()) {
            db2.setMaxSqlCacheSize(1);
        }
        try {
            sy0Var.b(g1.k(this.f23648b, db2));
        } catch (Throwable th2) {
            throw new e(f.f23641a, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sqLiteDatabase) {
        m.f(sqLiteDatabase, "sqLiteDatabase");
        try {
            this.f23649c.c(g1.k(this.f23648b, sqLiteDatabase));
        } catch (Throwable th2) {
            throw new e(f.f23642b, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase db2, int i4, int i10) {
        m.f(db2, "db");
        this.f23651e = true;
        try {
            this.f23649c.d(g1.k(this.f23648b, db2), i4, i10);
        } catch (Throwable th2) {
            throw new e(f.f23644d, th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase db2) {
        m.f(db2, "db");
        if (!this.f23651e) {
            try {
                this.f23649c.e(g1.k(this.f23648b, db2));
            } catch (Throwable th2) {
                throw new e(f.f23645e, th2);
            }
        }
        this.C = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sqLiteDatabase, int i4, int i10) {
        m.f(sqLiteDatabase, "sqLiteDatabase");
        this.f23651e = true;
        try {
            this.f23649c.f(g1.k(this.f23648b, sqLiteDatabase), i4, i10);
        } catch (Throwable th2) {
            throw new e(f.f23643c, th2);
        }
    }
}
