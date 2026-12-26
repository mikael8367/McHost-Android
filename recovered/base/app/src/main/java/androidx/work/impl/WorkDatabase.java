package androidx.work.impl;

import a6.b;
import a6.e;
import a6.h;
import a6.l;
import a6.n;
import a6.s;
import a6.x;
import android.content.Context;
import androidx.room.m0;
import java.util.concurrent.Executor;
import r5.a;
import s5.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends m0 {
    public static final m Companion = new m();

    public static final WorkDatabase create(Context context, Executor executor, a aVar, boolean z2) {
        Companion.getClass();
        return m.a(context, executor, aVar, z2);
    }

    public abstract b dependencyDao();

    public abstract e preferenceDao();

    public abstract h systemIdInfoDao();

    public abstract l workNameDao();

    public abstract n workProgressDao();

    public abstract s workSpecDao();

    public abstract x workTagDao();
}
