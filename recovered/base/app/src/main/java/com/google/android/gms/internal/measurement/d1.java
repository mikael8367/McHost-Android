package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ko1;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d1 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f17105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f1 f17106b;

    public d1(f1 f1Var) {
        this.f17105a = f1Var;
        if (f1Var.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f17106b = f1Var.i();
    }

    public static void b(int i4, List list) {
        int size = list.size() - i4;
        String strA = x8.b.a(new StringBuilder(String.valueOf(size).length() + 26), "Element at index ", size, " is null.");
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i4) {
                throw new NullPointerException(strA);
            }
            list.remove(size2);
        }
    }

    public final void c() {
        if (this.f17106b.g()) {
            return;
        }
        f1 f1VarI = this.f17105a.i();
        h2.f17271c.a(f1VarI.getClass()).b(f1VarI, this.f17106b);
        this.f17106b = f1VarI;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final d1 clone() {
        d1 d1Var = (d1) this.f17105a.s(5);
        d1Var.f17106b = e();
        return d1Var;
    }

    public final f1 e() {
        if (!this.f17106b.g()) {
            return this.f17106b;
        }
        f1 f1Var = this.f17106b;
        f1Var.getClass();
        h2.f17271c.a(f1Var.getClass()).a(f1Var);
        f1Var.h();
        return this.f17106b;
    }

    public final f1 f() {
        f1 f1VarE = e();
        f1VarE.getClass();
        if (f1.q(f1VarE, true)) {
            return f1VarE;
        }
        throw new o2();
    }

    public final void g(f1 f1Var) {
        f1 f1Var2 = this.f17105a;
        if (f1Var2.equals(f1Var)) {
            return;
        }
        if (!this.f17106b.g()) {
            f1 f1VarI = f1Var2.i();
            h2.f17271c.a(f1VarI.getClass()).b(f1VarI, this.f17106b);
            this.f17106b = f1VarI;
        }
        f1 f1Var3 = this.f17106b;
        h2.f17271c.a(f1Var3.getClass()).b(f1Var3, f1Var);
    }

    public final void h(byte[] bArr, int i4, x0 x0Var) throws r1 {
        if (!this.f17106b.g()) {
            f1 f1VarI = this.f17105a.i();
            h2.f17271c.a(f1VarI.getClass()).b(f1VarI, this.f17106b);
            this.f17106b = f1VarI;
        }
        try {
            h2.f17271c.a(this.f17106b.getClass()).e(this.f17106b, bArr, 0, i4, new ko1(x0Var));
        } catch (r1 e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
