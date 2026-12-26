package com.mcdroid.diagnostics;

import ag.c;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bg.a;
import bh.d;
import bh.e;
import cf.n5;
import java.io.IOException;
import kotlin.jvm.internal.m;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import ph.j;
import ug.e0;
import ug.p0;
import ze.v;
import ze.w;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticUploadWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticUploadWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        m.f(context, "context");
        m.f(parameters, "parameters");
    }

    public static final JSONObject a(DiagnosticUploadWorker diagnosticUploadWorker, Response response) throws IOException {
        j jVarL0;
        ResponseBody responseBody = response.C;
        if (responseBody == null || (jVarL0 = responseBody.l0()) == null) {
            throw new IOException("Missing receipt");
        }
        if (jVarL0.T(4097L)) {
            throw new IOException("Oversized receipt");
        }
        return new JSONObject(jVarL0.Z());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(c cVar) throws Throwable {
        v vVar;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i4 = vVar.f37496c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                vVar.f37496c = i4 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, (cg.c) cVar);
            }
        } else {
            vVar = new v(this, (cg.c) cVar);
        }
        Object objP = vVar.f37494a;
        a aVar = a.f2840a;
        int i10 = vVar.f37496c;
        if (i10 == 0) {
            n5.y(objP);
            e eVar = p0.f33590a;
            d dVar = d.f2868b;
            w wVar = new w(this, null);
            vVar.f37496c = 1;
            objP = e0.P(dVar, wVar, vVar);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objP);
        }
        m.e(objP, "withContext(...)");
        return objP;
    }
}
