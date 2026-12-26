package x9;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.xs;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f35659e = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f35660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35661d;

    public o0(j1 j1Var) {
        super(j1Var);
        this.f35660c = new l(this, ((j1) this.f20791a).f35593a);
    }

    @Override // x9.g0
    public final boolean A() {
        return false;
    }

    public final void B() {
        int iDelete;
        j1 j1Var = (j1) this.f20791a;
        x();
        try {
            SQLiteDatabase sQLiteDatabaseE = E();
            if (sQLiteDatabaseE == null || (iDelete = sQLiteDatabaseE.delete("messages", null, null)) <= 0) {
                return;
            }
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.f(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e10) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.f(e10, "Error resetting local analytics data. error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f A[PHI: r4
      0x006f: PHI (r4v4 int) = (r4v1 int), (r4v2 int), (r4v1 int) binds: [B:32:0x0080, B:28:0x006d, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public final void D() {
        j1 j1Var = (j1) this.f20791a;
        x();
        if (!this.f35661d && j1Var.f35593a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i4 = 5;
            for (int i10 = 0; i10 < 5; i10++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabaseE = E();
                        if (sQLiteDatabaseE == null) {
                            this.f35661d = true;
                            return;
                        }
                        sQLiteDatabaseE.beginTransaction();
                        sQLiteDatabaseE.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        sQLiteDatabaseE.setTransactionSuccessful();
                        sQLiteDatabaseE.endTransaction();
                        sQLiteDatabaseE.close();
                        return;
                    } catch (SQLiteException e10) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th2) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th2;
                            }
                        }
                        t0 t0Var = j1Var.f35599f;
                        j1.l(t0Var);
                        t0Var.f35750f.f(e10, "Error deleting app launch break from local database");
                        this.f35661d = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i4);
                    i4 += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e11) {
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.f(e11, "Error deleting app launch break from local database");
                    this.f35661d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.E.e("Error deleting app launch break from local database in reasonable time");
        }
    }

    public final SQLiteDatabase E() {
        if (this.f35661d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f35660c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f35661d = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:73:0x0120 A[Catch: all -> 0x0154, TRY_ENTER, TryCatch #10 {all -> 0x0154, blocks: (B:30:0x0088, B:32:0x008e, B:43:0x00ae, B:45:0x00cf, B:47:0x00d8, B:49:0x00de, B:59:0x00f8, B:73:0x0120, B:75:0x0126, B:76:0x0129, B:93:0x015b, B:83:0x0144), top: B:109:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x014b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0150 A[PHI: r8 r10 r17
      0x0150: PHI (r8v5 int) = (r8v3 int), (r8v3 int), (r8v6 int) binds: [B:79:0x013c, B:96:0x016d, B:87:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r10v7 android.database.sqlite.SQLiteDatabase) = 
      (r10v5 android.database.sqlite.SQLiteDatabase)
      (r10v6 android.database.sqlite.SQLiteDatabase)
      (r10v8 android.database.sqlite.SQLiteDatabase)
     binds: [B:79:0x013c, B:96:0x016d, B:87:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r17v7 boolean) = (r17v4 boolean), (r17v5 boolean), (r17v8 boolean) binds: [B:79:0x013c, B:96:0x016d, B:87:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x016a  */
    public final boolean F(int i4, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseE;
        boolean z2;
        boolean z8;
        Cursor cursorRawQuery;
        j1 j1Var = (j1) this.f20791a;
        x();
        boolean z10 = false;
        z10 = false;
        if (!this.f35661d) {
            g gVar = j1Var.f35597d;
            t0 t0Var = j1Var.f35599f;
            d0 d0Var = e0.W0;
            Cursor cursor = null;
            cursor = null;
            g4 g4VarB = gVar.K(null, d0Var) ? j1Var.q().B(null) : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, Integer.valueOf(i4));
            contentValues.put("entry", bArr);
            if (j1Var.f35597d.K(null, d0Var) && g4VarB != null) {
                contentValues.put("app_version", g4VarB.f35548c);
                contentValues.put("app_version_int", Long.valueOf(g4VarB.F));
            }
            int i10 = 5;
            int i11 = 0;
            for (int i12 = 5; i11 < i12; i12 = 5) {
                try {
                    sQLiteDatabaseE = E();
                    if (sQLiteDatabaseE == null) {
                        this.f35661d = true;
                    } else {
                        try {
                            sQLiteDatabaseE.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseE.rawQuery("select count(1) from messages", null);
                            long j = 0;
                            if (cursorRawQuery != null) {
                                try {
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            j = cursorRawQuery.getLong(z10 ? 1 : 0);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = cursorRawQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseE != null) {
                                            sQLiteDatabaseE.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    z2 = z10 ? 1 : 0;
                                    SystemClock.sleep(i10);
                                    i10 += 20;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseE != null) {
                                        sQLiteDatabaseE.close();
                                    }
                                    i11++;
                                    z10 = z2;
                                } catch (SQLiteFullException e10) {
                                    e = e10;
                                    z2 = z10 ? 1 : 0;
                                    j1.l(t0Var);
                                    t0Var.f35750f.f(e, "Error writing entry; local database full");
                                    this.f35661d = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseE != null) {
                                        sQLiteDatabaseE.close();
                                    }
                                    i11++;
                                    z10 = z2;
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    z2 = z10 ? 1 : 0;
                                    z8 = true;
                                    if (sQLiteDatabaseE != null) {
                                        sQLiteDatabaseE.endTransaction();
                                    }
                                    j1.l(t0Var);
                                    t0Var.f35750f.f(e, "Error writing entry to local database");
                                    this.f35661d = z8;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseE != null) {
                                        sQLiteDatabaseE.close();
                                    }
                                    i11++;
                                    z10 = z2;
                                }
                            }
                            if (j >= 100000) {
                                j1.l(t0Var);
                                t0Var.f35750f.e("Data loss, local db full");
                                long j10 = 100001 - j;
                                long jDelete = sQLiteDatabaseE.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j10)});
                                if (jDelete != j10) {
                                    j1.l(t0Var);
                                    xs xsVar = t0Var.f35750f;
                                    z2 = z10 ? 1 : 0;
                                    try {
                                        try {
                                            z8 = true;
                                            try {
                                                xsVar.h("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j10), Long.valueOf(jDelete), Long.valueOf(j10 - jDelete));
                                            } catch (SQLiteFullException e12) {
                                                e = e12;
                                                j1.l(t0Var);
                                                t0Var.f35750f.f(e, "Error writing entry; local database full");
                                                this.f35661d = true;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseE != null) {
                                                    sQLiteDatabaseE.close();
                                                }
                                                i11++;
                                                z10 = z2;
                                            } catch (SQLiteException e13) {
                                                e = e13;
                                                if (sQLiteDatabaseE != null) {
                                                    sQLiteDatabaseE.endTransaction();
                                                }
                                                j1.l(t0Var);
                                                t0Var.f35750f.f(e, "Error writing entry to local database");
                                                this.f35661d = z8;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseE != null) {
                                                    sQLiteDatabaseE.close();
                                                }
                                                i11++;
                                                z10 = z2;
                                            }
                                        } catch (SQLiteDatabaseLockedException unused2) {
                                            SystemClock.sleep(i10);
                                            i10 += 20;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            if (sQLiteDatabaseE != null) {
                                                sQLiteDatabaseE.close();
                                            }
                                            i11++;
                                            z10 = z2;
                                        }
                                    } catch (SQLiteFullException e14) {
                                        e = e14;
                                        j1.l(t0Var);
                                        t0Var.f35750f.f(e, "Error writing entry; local database full");
                                        this.f35661d = true;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseE != null) {
                                            sQLiteDatabaseE.close();
                                        }
                                        i11++;
                                        z10 = z2;
                                    } catch (SQLiteException e15) {
                                        e = e15;
                                        z8 = true;
                                        if (sQLiteDatabaseE != null && sQLiteDatabaseE.inTransaction()) {
                                            sQLiteDatabaseE.endTransaction();
                                        }
                                        j1.l(t0Var);
                                        t0Var.f35750f.f(e, "Error writing entry to local database");
                                        this.f35661d = z8;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseE != null) {
                                            sQLiteDatabaseE.close();
                                        }
                                        i11++;
                                        z10 = z2;
                                    }
                                } else {
                                    z2 = z10 ? 1 : 0;
                                    z8 = true;
                                }
                            } else {
                                z2 = z10 ? 1 : 0;
                                z8 = true;
                            }
                            sQLiteDatabaseE.insertOrThrow("messages", null, contentValues);
                            sQLiteDatabaseE.setTransactionSuccessful();
                            sQLiteDatabaseE.endTransaction();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabaseE.close();
                            return z8;
                        } catch (SQLiteDatabaseLockedException unused3) {
                            z2 = z10 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteFullException e16) {
                            e = e16;
                            z2 = z10 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteException e17) {
                            e = e17;
                            z2 = z10 ? 1 : 0;
                            z8 = true;
                            cursorRawQuery = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    z2 = z10 ? 1 : 0;
                    sQLiteDatabaseE = null;
                    cursorRawQuery = null;
                } catch (SQLiteFullException e18) {
                    e = e18;
                    z2 = z10 ? 1 : 0;
                    sQLiteDatabaseE = null;
                    cursorRawQuery = null;
                } catch (SQLiteException e19) {
                    e = e19;
                    z2 = z10 ? 1 : 0;
                    z8 = true;
                    sQLiteDatabaseE = null;
                    cursorRawQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseE = null;
                }
            }
            boolean z11 = z10 ? 1 : 0;
            j1.l(t0Var);
            t0Var.J.e("Failed to write entry to local database");
            return z11;
        }
        return z10;
    }
}
