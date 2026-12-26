package i5;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h5.e f23631a;

    public /* synthetic */ b(h5.e eVar) {
        this.f23631a = eVar;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        m.c(sQLiteQuery);
        this.f23631a.k(new i(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
