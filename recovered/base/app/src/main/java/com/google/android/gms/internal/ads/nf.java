package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConditionVariable f10878c = new ConditionVariable();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile lx0 f10879d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Random f10880e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hg f10881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Boolean f10882b;

    public nf(hg hgVar) {
        this.f10881a = hgVar;
        hgVar.f8637b.execute(new g(this, 6));
    }

    public final void a(int i4, int i10, long j, String str, Exception exc) {
        try {
            f10878c.block();
            if (!this.f10882b.booleanValue() || f10879d == null) {
                return;
            }
            rd rdVarZ = ud.z();
            String packageName = this.f10881a.f8636a.getPackageName();
            rdVarZ.c();
            ((ud) rdVarZ.f6964b).A(packageName);
            rdVarZ.c();
            ((ud) rdVarZ.f6964b).B(j);
            if (str != null) {
                rdVarZ.c();
                ((ud) rdVarZ.f6964b).E(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                String string = stringWriter.toString();
                rdVarZ.c();
                ((ud) rdVarZ.f6964b).C(string);
                String name = exc.getClass().getName();
                rdVarZ.c();
                ((ud) rdVarZ.f6964b).D(name);
            }
            lx0 lx0Var = f10879d;
            byte[] bArrB = ((ud) rdVarZ.e()).b();
            lx0Var.getClass();
            bi.b bVar = new bi.b(lx0Var, bArrB);
            bVar.f2893c = i4;
            if (i10 != -1) {
                bVar.f2892b = i10;
            }
            bVar.l();
        } catch (Exception unused) {
        }
    }
}
