package k7;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f25485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d7.i f25486b;

    public /* synthetic */ f(long j, d7.i iVar) {
        this.f25485a = j;
        this.f25486b = iVar;
    }

    @Override // k7.g
    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f25485a));
        d7.i iVar = this.f25486b;
        String str = iVar.f19455a;
        a7.d dVar = iVar.f19457c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(n7.a.a(dVar))}) < 1) {
            contentValues.put("backend_name", iVar.f19455a);
            contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(n7.a.a(dVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }
}
