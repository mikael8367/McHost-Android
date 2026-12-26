package i5;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends i implements h5.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f23660b;

    public j(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f23660b = sQLiteStatement;
    }

    @Override // h5.f
    public final void a() {
        this.f23660b.execute();
    }

    @Override // h5.f
    public final long g0() {
        return this.f23660b.executeInsert();
    }

    @Override // h5.f
    public final int q() {
        return this.f23660b.executeUpdateDelete();
    }
}
