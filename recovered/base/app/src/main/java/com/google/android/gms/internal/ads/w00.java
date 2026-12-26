package com.google.android.gms.internal.ads;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14026c;

    public w00(int i4) {
        switch (i4) {
            case 2:
                this.f14025b = new LinkedHashMap();
                this.f14024a = c1.c.f2936b;
                break;
            default:
                this.f14024a = 0L;
                this.f14025b = oh.f11325a;
                this.f14026c = null;
                break;
        }
    }

    public List a() {
        List list;
        x9.m mVar = (x9.m) this.f14026c;
        ArrayList arrayList = new ArrayList();
        String str = (String) this.f14025b;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = mVar.q0().query("raw_events", new String[]{"rowid", MediationMetaData.KEY_NAME, "timestamp", "metadata_fingerprint", "data", "realtime", "elapsed_time"}, "app_id = ? and rowid > ?", new String[]{str, String.valueOf(this.f14024a)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j = cursorQuery.getLong(0);
                        long j10 = cursorQuery.getLong(3);
                        boolean z2 = cursorQuery.getLong(5) == 1;
                        long j11 = cursorQuery.getLong(6);
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j > this.f14024a) {
                            this.f14024a = j;
                        }
                        try {
                            com.google.android.gms.internal.measurement.n9 n9Var = (com.google.android.gms.internal.measurement.n9) x9.b4.k0(com.google.android.gms.internal.measurement.o9.J(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            n9Var.q(string);
                            long j12 = cursorQuery.getLong(2);
                            n9Var.c();
                            ((com.google.android.gms.internal.measurement.o9) n9Var.f17106b).Q(j12);
                            n9Var.c();
                            ((com.google.android.gms.internal.measurement.o9) n9Var.f17106b).t(j11);
                            arrayList.add(new x9.k(j, j10, z2, (com.google.android.gms.internal.measurement.o9) n9Var.f()));
                        } catch (IOException e10) {
                            x9.t0 t0Var = ((x9.j1) mVar.f20791a).f35599f;
                            x9.j1.l(t0Var);
                            t0Var.f35750f.g("Data loss. Failed to merge raw event. appId", x9.t0.G(str), e10);
                        }
                    } while (cursorQuery.moveToNext());
                    list = arrayList;
                } else {
                    list = Collections.EMPTY_LIST;
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e11) {
            x9.t0 t0Var2 = ((x9.j1) mVar.f20791a).f35599f;
            x9.j1.l(t0Var2);
            t0Var2.f35750f.g("Data loss. Error querying raw events batch. appId", x9.t0.G(str), e11);
            list = arrayList;
        }
        return list;
    }

    public i10 b() {
        Object obj;
        if (!((oh) this.f14025b).g() && (obj = this.f14026c) != null) {
            iz.l(((oh) this.f14025b).e(obj) != -1);
        }
        return new i10(this);
    }
}
