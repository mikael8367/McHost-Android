package k7;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements d, l7.c, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a7.c f25489f = new a7.c("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f25490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m7.a f25491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m7.a f25492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f25493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uf.a f25494e;

    public i(m7.a aVar, m7.a aVar2, a aVar3, k kVar, uf.a aVar4) {
        this.f25490a = kVar;
        this.f25491b = aVar;
        this.f25492c = aVar2;
        this.f25493d = aVar3;
        this.f25494e = aVar4;
    }

    public static Long I(SQLiteDatabase sQLiteDatabase, d7.i iVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(iVar.f19455a, String.valueOf(n7.a.a(iVar.f19457c))));
        byte[] bArr = iVar.f19456b;
        if (bArr != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb2.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String n0(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((b) it.next()).f25480a);
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static Object o0(Cursor cursor, g gVar) {
        try {
            return gVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final Object Q(g gVar) {
        SQLiteDatabase sQLiteDatabaseK = k();
        sQLiteDatabaseK.beginTransaction();
        try {
            Object objApply = gVar.apply(sQLiteDatabaseK);
            sQLiteDatabaseK.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseK.endTransaction();
        }
    }

    public final ArrayList X(SQLiteDatabase sQLiteDatabase, d7.i iVar, int i4) {
        ArrayList arrayList = new ArrayList();
        Long lI = I(sQLiteDatabase, iVar);
        if (lI == null) {
            return arrayList;
        }
        o0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lI.toString()}, null, null, null, String.valueOf(i4)), new ad.b(5, this, arrayList, iVar));
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f25490a.close();
    }

    public final SQLiteDatabase k() {
        k kVar = this.f25490a;
        Objects.requireNonNull(kVar);
        m7.a aVar = this.f25492c;
        long jB = aVar.b();
        while (true) {
            try {
                return kVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.b() >= ((long) this.f25493d.f25477c) + jB) {
                    throw new l7.a("Timed out while trying to open db.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final void l0(long j, g7.c cVar, String str) {
        Q(new eb.a(str, cVar, j));
    }

    public final Object m0(l7.b bVar) {
        SQLiteDatabase sQLiteDatabaseK = k();
        m7.a aVar = this.f25492c;
        long jB = aVar.b();
        while (true) {
            try {
                sQLiteDatabaseK.beginTransaction();
                try {
                    Object objA = bVar.a();
                    sQLiteDatabaseK.setTransactionSuccessful();
                    return objA;
                } finally {
                    sQLiteDatabaseK.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.b() >= ((long) this.f25493d.f25477c) + jB) {
                    throw new l7.a("Timed out while trying to acquire the lock.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
