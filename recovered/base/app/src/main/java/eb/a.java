package eb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import d7.i;
import java.util.HashMap;
import k7.f;
import k7.g;
import kb.p1;
import zc.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements bc.a, l7.b, g, Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f20837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20839c;

    public /* synthetic */ a(Object obj, long j, Object obj2) {
        this.f20838b = obj;
        this.f20837a = j;
        this.f20839c = obj2;
    }

    @Override // l7.b
    public Object a() {
        com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f20838b;
        i iVar = (i) this.f20839c;
        k7.d dVar2 = (k7.d) dVar.f15909c;
        long jB = ((m7.a) dVar.f15913g).b() + this.f20837a;
        k7.i iVar2 = (k7.i) dVar2;
        iVar2.getClass();
        iVar2.Q(new f(jB, iVar));
        return null;
    }

    @Override // k7.g
    public Object apply(Object obj) {
        String str = (String) this.f20838b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i4 = ((g7.c) this.f20839c).f22107a;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i4)});
        try {
            boolean z2 = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.f20837a;
            if (z2) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i4)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i4));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th2) {
            cursorRawQuery.close();
            throw th2;
        }
    }

    @Override // bc.a
    public void e(bc.b bVar) {
        ((b) bVar.get()).d((String) this.f20838b, this.f20837a, (p1) this.f20839c);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return ((e) this.f20838b).b(task, this.f20837a, (HashMap) this.f20839c);
    }

    public /* synthetic */ a(Object obj, Object obj2, long j) {
        this.f20838b = obj;
        this.f20839c = obj2;
        this.f20837a = j;
    }
}
